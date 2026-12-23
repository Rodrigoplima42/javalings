package javalings;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;

/** A lista de exercícios e o progresso do aluno. */
final class Curso {
    private final Path arquivoProgresso;
    private final List<Exercicio> exercicios;
    private final Set<String> feitos = new TreeSet<>();

    Curso(Path raiz) throws IOException {
        arquivoProgresso = raiz.resolve(".progresso");
        Path originais = raiz.resolve("conteudo/originais");
        try (var arquivos = Files.walk(originais)) {
            exercicios = arquivos
                    .filter(a -> a.toString().endsWith(".java"))
                    .sorted()
                    .map(a -> new Exercicio(raiz,
                            a.getParent().getFileName().toString(),
                            a.getFileName().toString().replace(".java", "")))
                    .toList();
        }
        if (Files.exists(arquivoProgresso)) {
            feitos.addAll(Files.readAllLines(arquivoProgresso));
        }
    }

    /** Cria em exercicios/ as cópias que ainda não existem, sem tocar nas que o aluno já editou. */
    void prepararExercicios() throws IOException {
        for (Exercicio e : exercicios) {
            if (Files.notExists(e.arquivo())) copiarOriginal(e);
        }
    }

    List<Exercicio> exercicios() {
        return exercicios;
    }

    List<String> topicos() {
        return exercicios.stream().map(Exercicio::topico).distinct().toList();
    }

    List<Exercicio> doTopico(String topico) {
        return exercicios.stream().filter(e -> e.topico().equals(topico)).toList();
    }

    Optional<Exercicio> porNumero(int numero) {
        return exercicios.stream().filter(e -> e.numero() == numero).findFirst();
    }

    boolean feito(Exercicio e) {
        return feitos.contains(e.nome());
    }

    long totalFeitos() {
        return exercicios.stream().filter(this::feito).count();
    }

    void marcarFeito(Exercicio e) throws IOException {
        if (feitos.add(e.nome())) salvar();
    }

    void recomecar(Exercicio e) throws IOException {
        copiarOriginal(e);
        if (feitos.remove(e.nome())) salvar();
    }

    void recomecarTudo() throws IOException {
        for (Exercicio e : exercicios) copiarOriginal(e);
        feitos.clear();
        salvar();
    }

    Optional<Exercicio> primeiroPendente() {
        return exercicios.stream().filter(e -> !feito(e)).findFirst();
    }

    /** O próximo pendente depois do atual; se não houver, volta aos que foram pulados. */
    Optional<Exercicio> proximoPendente(Exercicio atual) {
        return exercicios.stream()
                .filter(e -> e.numero() > atual.numero() && !feito(e))
                .findFirst()
                .or(this::primeiroPendente);
    }

    private void copiarOriginal(Exercicio e) throws IOException {
        Files.createDirectories(e.arquivo().getParent());
        Files.copy(e.original(), e.arquivo(), StandardCopyOption.REPLACE_EXISTING);
    }

    private void salvar() throws IOException {
        Files.write(arquivoProgresso, feitos);
    }
}
