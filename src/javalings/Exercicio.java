package javalings;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

/**
 * Um exercício do curso. O original, a solução, as dicas e a teoria ficam em conteudo/ e nunca
 * mudam; o aluno edita a cópia que está em exercicios/.
 */
record Exercicio(Path raiz, String topico, String nome) {

    private static final String MARCA_SAIDA = "// Saída esperada:";
    private static final String PREFIXO_SAIDA = "//   ";

    /** Ex042_Sobrecarga -> 42 */
    int numero() {
        return Integer.parseInt(nome.substring(2, 5));
    }

    /** A primeira linha do arquivo é sempre "// Exercício 42: Título". */
    String titulo() {
        String primeira = ler(original()).lines().findFirst().orElse("");
        return primeira.substring(primeira.indexOf(':') + 1).strip();
    }

    Path arquivo() {
        return raiz.resolve("exercicios").resolve(topico).resolve(nome + ".java");
    }

    Path original() {
        return raiz.resolve("conteudo/originais").resolve(topico).resolve(nome + ".java");
    }

    Path solucao() {
        return raiz.resolve("conteudo/solucoes").resolve(topico).resolve(nome + ".java");
    }

    /** Dicas da mais leve para a mais direta, separadas por uma linha com "~". */
    List<String> dicas() {
        Path arquivo = raiz.resolve("conteudo/dicas").resolve(topico).resolve(nome + ".txt");
        return Stream.of(ler(arquivo).split("(?m)^~$")).map(String::strip).toList();
    }

    /** O que está por trás do exercício. A primeira linha é o título. Vazio se não houver. */
    String teoria() {
        Path arquivo = raiz.resolve("conteudo/teoria").resolve(topico).resolve(nome + ".txt");
        return Files.exists(arquivo) ? ler(arquivo).strip() : "";
    }

    /** A saída esperada fica nos comentários do cabeçalho, para o aluno também poder ver. */
    Optional<String> saidaEsperada() {
        var linhas = new ArrayList<String>();
        boolean dentro = false;
        for (String linha : ler(original()).lines().toList()) {
            if (linha.equals(MARCA_SAIDA)) {
                dentro = true;
            } else if (dentro) {
                if (!linha.startsWith(PREFIXO_SAIDA)) break;
                linhas.add(linha.substring(PREFIXO_SAIDA.length()));
            }
        }
        return dentro ? Optional.of(String.join("\n", linhas)) : Optional.empty();
    }

    static String ler(Path arquivo) {
        try {
            return Files.readString(arquivo);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
