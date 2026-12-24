package javalings;

import java.nio.file.Path;
import java.util.Optional;

public final class Main {
    private static final String AJUDA = """
            Uso: ./javalings [comando]

              (sem comando)       modo interativo: reavalia a cada vez que você salva o arquivo
              rodar [n]           avalia um exercício uma vez
              dica [n] [quantas]  mostra a primeira dica, ou as primeiras "quantas"
              teoria [n]          explica a teoria por trás do exercício
              lista               mostra todos os exercícios e o que já foi feito
              recomecar <n>       devolve o exercício ao estado original
              validar             confere o conteúdo do curso (para quem edita os exercícios)
              ajuda               mostra este texto

            Sem o número, rodar, dica e teoria usam o primeiro exercício pendente.""";

    private Main() {}

    public static void main(String[] args) throws Exception {
        Path raiz = Path.of(System.getProperty("javalings.raiz", "")).toAbsolutePath();
        var curso = new Curso(raiz);
        curso.prepararExercicios();
        System.exit(executar(args, curso, new Executor(raiz)));
    }

    private static int executar(String[] args, Curso curso, Executor executor) throws Exception {
        String comando = args.length == 0 ? "" : args[0];
        switch (comando) {
            case "" -> {
                // Com tudo feito, abre no último: é pelo menu que se revê um exercício ou se reseta tudo.
                Exercicio inicial = curso.primeiroPendente().orElse(curso.exercicios().getLast());
                try (var terminal = new Terminal()) {
                    new ModoInterativo(curso, executor, terminal).rodar(inicial);
                }
                return 0;
            }
            case "rodar" -> {
                Optional<Exercicio> e = escolher(args, curso);
                if (e.isEmpty()) return 1;
                Resultado resultado = executor.avaliar(e.get(), e.get().arquivo());
                boolean passou = resultado instanceof Resultado.Passou;
                if (passou) curso.marcarFeito(e.get());
                Tela.cabecalho(curso, e.get());
                Tela.resultado(resultado);
                if (passou) Tela.solucao(e.get());
                return passou ? 0 : 1;
            }
            case "dica" -> {
                Optional<Exercicio> e = escolher(args, curso);
                if (e.isEmpty()) return 1;
                int quantas = args.length > 2 ? numero(args[2]).orElse(1) : 1;
                Tela.cabecalho(curso, e.get());
                Tela.dicas(e.get(), executor.avaliar(e.get(), e.get().arquivo()), quantas);
                return 0;
            }
            case "teoria" -> {
                Optional<Exercicio> e = escolher(args, curso);
                if (e.isEmpty()) return 1;
                Tela.cabecalho(curso, e.get());
                Tela.teoria(e.get());
                return 0;
            }
            case "lista" -> {
                Tela.listaCompleta(curso);
                return 0;
            }
            case "recomecar" -> {
                if (args.length < 2) {
                    System.err.println("Diga qual exercício: ./javalings recomecar 12");
                    return 1;
                }
                Optional<Exercicio> e = escolher(args, curso);
                if (e.isEmpty()) return 1;
                curso.recomecar(e.get());
                System.out.println("Pronto: " + Tela.caminho(e.get().arquivo()) + " voltou ao original.");
                return 0;
            }
            case "validar" -> {
                return new Validador(executor).validar(curso.exercicios()) ? 0 : 1;
            }
            case "ajuda", "-h", "--help" -> {
                System.out.println(AJUDA);
                return 0;
            }
            default -> {
                System.err.println("Não conheço o comando \"" + comando + "\".\n\n" + AJUDA);
                return 1;
            }
        }
    }

    /** O exercício pedido no segundo argumento ou, sem ele, o primeiro pendente. */
    private static Optional<Exercicio> escolher(String[] args, Curso curso) {
        if (args.length < 2) {
            Optional<Exercicio> pendente = curso.primeiroPendente();
            if (pendente.isEmpty()) Tela.fim();
            return pendente;
        }
        Optional<Exercicio> escolhido = numero(args[1]).flatMap(curso::porNumero);
        if (escolhido.isEmpty()) System.err.println("Não existe o exercício \"" + args[1] + "\".");
        return escolhido;
    }

    private static Optional<Integer> numero(String texto) {
        try {
            return Optional.of(Integer.valueOf(texto));
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }
}
