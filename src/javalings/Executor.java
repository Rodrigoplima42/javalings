package javalings;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.ToolProvider;

/** Compila um exercício e o roda em outro processo, para que nada nele derrube o javalings. */
final class Executor {
    private static final int LIMITE_SEGUNDOS = 10;
    private static final int LIMITE_CARACTERES = 50_000;

    private final JavaCompiler compilador = ToolProvider.getSystemJavaCompiler();
    private final Path lib;
    private final Path temporario;

    Executor(Path raiz) throws IOException {
        lib = raiz.resolve("lib");
        temporario = Files.createTempDirectory("javalings-");
        // No encerramento, e não em um close(), para limpar também depois de um Ctrl+C.
        Runtime.getRuntime().addShutdownHook(new Thread(this::apagarTemporarios));
    }

    Resultado avaliar(Exercicio exercicio, Path fonte) throws IOException, InterruptedException {
        Path classes = Files.createTempDirectory(temporario, exercicio.nome());
        List<Resultado.Erro> erros = compilar(fonte, classes);
        return erros.isEmpty() ? rodar(exercicio, classes) : new Resultado.NaoCompila(erros);
    }

    private List<Resultado.Erro> compilar(Path fonte, Path classes) throws IOException {
        var coletor = new DiagnosticCollector<JavaFileObject>();
        try (var arquivos = compilador.getStandardFileManager(coletor, Locale.ENGLISH, StandardCharsets.UTF_8)) {
            // O -sourcepath faz o javac achar e compilar lib/Teste.java quando o exercício o usa.
            // O -g guarda os nomes das variáveis, que aparecem na mensagem de NullPointerException.
            var opcoes = List.of("-d", classes.toString(), "-cp", classes.toString(),
                    "-sourcepath", lib.toString(), "-g", "-proc:none", "-Xlint:none");
            compilador.getTask(null, arquivos, coletor, opcoes, null, arquivos.getJavaFileObjects(fonte)).call();
        }
        List<String> linhas = Files.readAllLines(fonte);
        return coletor.getDiagnostics().stream()
                .filter(d -> d.getKind() == Diagnostic.Kind.ERROR)
                .map(d -> converter(d, linhas))
                .toList();
    }

    private static Resultado.Erro converter(Diagnostic<?> d, List<String> linhas) {
        long linha = d.getLineNumber();
        String trecho = linha >= 1 && linha <= linhas.size() ? linhas.get((int) linha - 1) : "";
        return new Resultado.Erro(d.getCode().replace("compiler.err.", ""),
                encurtarNomes(d.getMessage(Locale.ENGLISH)), linha, d.getColumnNumber(), trecho);
    }

    /** java.util.List -> List, Ex081_Enum.Tamanho -> Tamanho */
    private static String encurtarNomes(String mensagem) {
        return mensagem.replaceAll("\\b(?:java\\.(?:[a-z]+\\.)+|Ex\\d{3}_\\w+\\.)(?=[A-Z])", "");
    }

    private Resultado rodar(Exercicio exercicio, Path classes) throws IOException, InterruptedException {
        String java = Path.of(System.getProperty("java.home"), "bin", "java").toString();
        var construtor = new ProcessBuilder(java, "-XX:TieredStopAtLevel=1", "-XX:+UseSerialGC", "-Xmx256m",
                "-XX:MaxJavaStackTraceDepth=50", // a pilha de um StackOverflowError passaria do limite de saída
                "-Dstdout.encoding=UTF-8", "-Dstderr.encoding=UTF-8",
                "-cp", classes.toString(), exercicio.nome());
        construtor.redirectErrorStream(true);
        construtor.environment().remove("JAVA_TOOL_OPTIONS");

        Process processo = construtor.start();
        processo.getOutputStream().close();

        var buffer = new StringBuffer();
        Thread leitor = Thread.ofVirtual().start(() -> lerSaida(processo, buffer));
        boolean terminou = processo.waitFor(LIMITE_SEGUNDOS, TimeUnit.SECONDS);
        if (!terminou) processo.destroyForcibly().waitFor();
        leitor.join();

        if (!terminou || buffer.length() > LIMITE_CARACTERES) {
            return new Resultado.NaoTerminou(buffer.toString());
        }
        String saida = normalizar(buffer.toString());
        if (processo.exitValue() != 0) {
            return new Resultado.Falhou(saida);
        }
        String esperada = exercicio.saidaEsperada().map(Executor::normalizar).orElse(saida);
        return saida.equals(esperada)
                ? new Resultado.Passou(saida)
                : new Resultado.SaidaDiferente(esperada, saida);
    }

    private static void lerSaida(Process processo, StringBuffer destino) {
        try (var leitor = processo.inputReader(StandardCharsets.UTF_8)) {
            var pedaco = new char[4096];
            int lidos;
            while ((lidos = leitor.read(pedaco)) > 0) {
                destino.append(pedaco, 0, lidos);
                if (destino.length() > LIMITE_CARACTERES) {
                    processo.destroyForcibly();
                    return;
                }
            }
        } catch (IOException e) {
            // O processo foi encerrado no meio da leitura; fica o que já foi lido.
        }
    }

    /** Ignora espaços no fim das linhas e linhas em branco no fim do texto. */
    private static String normalizar(String texto) {
        return String.join("\n", texto.lines().map(String::stripTrailing).toList()).stripTrailing();
    }

    private void apagarTemporarios() {
        try (var arquivos = Files.walk(temporario)) {
            for (Path p : arquivos.sorted(Comparator.reverseOrder()).toList()) Files.delete(p);
        } catch (IOException e) {
            // Sobrou lixo na pasta temporária do sistema, que ele mesmo limpa depois.
        }
    }
}
