package javalings;

import static javalings.Terminal.amarelo;
import static javalings.Terminal.apagado;
import static javalings.Terminal.ciano;
import static javalings.Terminal.negrito;
import static javalings.Terminal.verde;
import static javalings.Terminal.vermelho;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Tudo o que é impresso na tela. */
final class Tela {
    private static final int MAX_ERROS = 3;
    private static final int MAX_LINHAS_PILHA = 4;
    private static final int MAX_LINHAS_SEM_FIM = 8;
    private static final int LARGURA_BARRA = 30;

    private Tela() {}

    static void cabecalho(Curso curso, Exercicio e) {
        int total = curso.exercicios().size();
        long feitos = curso.totalFeitos();
        int cheio = (int) (feitos * LARGURA_BARRA / total);
        System.out.println(negrito("JAVALINGS") + "  " + verde("█".repeat(cheio))
                + apagado("░".repeat(LARGURA_BARRA - cheio)) + "  " + feitos + "/" + total);
        System.out.println();
        System.out.println(negrito("Exercício " + e.numero() + ": " + e.titulo()));
        System.out.println(ciano(caminho(e.arquivo())));
        System.out.println();
    }

    static void resultado(Resultado resultado) {
        switch (resultado) {
            case Resultado.Passou(var saida) -> {
                imprimirSaida(saida);
                System.out.println(verde(negrito("✓ Passou!")));
            }
            case Resultado.NaoCompila(var erros) -> {
                System.out.println(vermelho(negrito("✗ Ainda não compila")));
                System.out.println();
                erros.stream().limit(MAX_ERROS).forEach(Tela::erro);
                if (erros.size() > MAX_ERROS) {
                    System.out.println(apagado("... e mais " + (erros.size() - MAX_ERROS)
                            + " erro(s). Comece pelo primeiro: os outros costumam ser consequência."));
                }
            }
            case Resultado.Falhou(var saida) -> {
                imprimirSaida(encurtarPilha(saida));
                System.out.println(vermelho(negrito("✗ Compila, mas ainda não está certo")));
            }
            case Resultado.SaidaDiferente(var esperada, var obtida) -> {
                imprimirSaida(obtida);
                System.out.println(vermelho(negrito("✗ Compila, mas a saída não é a esperada")));
                primeiraDiferenca(esperada, obtida);
            }
            case Resultado.NaoTerminou(var saida) -> {
                imprimirSaida(String.join("\n", saida.lines().limit(MAX_LINHAS_SEM_FIM).toList()));
                System.out.println(vermelho(negrito("✗ O programa não termina")));
            }
        }
    }

    private static void erro(Resultado.Erro erro) {
        System.out.println(vermelho("linha " + erro.linha() + ": ") + erro.mensagem());
        if (!erro.trecho().isBlank()) {
            String margem = String.format("%5d | ", erro.linha());
            System.out.println(apagado(margem) + erro.trecho());
            int coluna = (int) Math.max(erro.coluna() - 1, 0);
            System.out.println(" ".repeat(margem.length() + coluna) + vermelho("^"));
        }
        System.out.println();
    }

    private static void imprimirSaida(String saida) {
        if (saida.isBlank()) return;
        System.out.println(apagado("Saída do programa:"));
        for (String linha : saida.lines().toList()) {
            String texto = "  " + linha;
            if (linha.startsWith("✓")) texto = verde(texto);
            if (linha.startsWith("✗")) texto = vermelho(texto);
            System.out.println(texto);
        }
        System.out.println();
    }

    private static void primeiraDiferenca(String esperada, String obtida) {
        List<String> a = esperada.lines().toList();
        List<String> b = obtida.lines().toList();
        for (int i = 0; i < Math.max(a.size(), b.size()); i++) {
            String linhaEsperada = i < a.size() ? '"' + a.get(i) + '"' : "(nada)";
            String linhaObtida = i < b.size() ? '"' + b.get(i) + '"' : "(nada)";
            if (!linhaEsperada.equals(linhaObtida)) {
                System.out.println("  A primeira diferença está na linha " + (i + 1) + " da saída:");
                System.out.println("    esperado: " + linhaEsperada);
                System.out.println("    obtido:   " + linhaObtida);
                return;
            }
        }
    }

    /** Tira da pilha de chamadas o que é interno do Java e corta as repetições. */
    private static String encurtarPilha(String saida) {
        var linhas = new ArrayList<String>();
        int pilha = 0;
        for (String linha : saida.lines().toList()) {
            if (!linha.startsWith("\tat ")) {
                pilha = 0;
                linhas.add(linha);
            } else if (!linha.startsWith("\tat java.base/")) {
                pilha++;
                if (pilha <= MAX_LINHAS_PILHA) linhas.add("    " + linha.strip());
                if (pilha == MAX_LINHAS_PILHA + 1) linhas.add("    ...");
            }
        }
        return String.join("\n", linhas);
    }

    /** O botão de dica: explica o erro atual e mostra as primeiras dicas do exercício. */
    static void dicas(Exercicio e, Resultado resultado, int quantas) {
        System.out.println();
        Explicador.explicar(resultado).ifPresent(texto -> {
            System.out.println(amarelo(negrito("O que esse erro quer dizer")));
            System.out.println(texto.stripTrailing().indent(2));
        });
        List<String> dicas = e.dicas();
        int visiveis = Math.min(quantas, dicas.size());
        for (int i = 0; i < visiveis; i++) {
            System.out.println(amarelo(negrito("Dica " + (i + 1) + " de " + dicas.size())));
            System.out.println(dicas.get(i).indent(2));
        }
    }

    /** O botão de teoria: o que está por trás do exercício, sem entregar a resposta. */
    static void teoria(Exercicio e) {
        List<String> linhas = e.teoria().lines().toList();
        if (linhas.isEmpty()) return;
        System.out.println(amarelo(negrito("Teoria: " + linhas.getFirst())));
        // Os exemplos de código são as linhas recuadas, coloridas juntas: um texto pode ocupar várias.
        var codigo = new ArrayList<String>();
        for (String linha : linhas.subList(1, linhas.size())) {
            if (linha.startsWith("    ")) {
                codigo.add(linha);
                continue;
            }
            imprimirCodigo(codigo);
            System.out.println(linha.isEmpty() ? "" : "  " + linha);
        }
        imprimirCodigo(codigo);
    }

    private static void imprimirCodigo(List<String> codigo) {
        Realce.colorir(String.join("\n", codigo)).lines().forEach(linha -> System.out.println("  " + linha));
        codigo.clear();
    }

    static void solucao(Exercicio e) {
        System.out.println(apagado("Compare com uma solução possível: " + caminho(e.solucao())));
    }

    /** Uma linha por tópico, para caber na tela. */
    static void mapa(Curso curso, Exercicio atual) {
        System.out.println(negrito("Progresso: " + curso.totalFeitos() + "/" + curso.exercicios().size()));
        System.out.println();
        for (String topico : curso.topicos()) {
            List<Exercicio> lista = curso.doTopico(topico);
            var marcas = new StringBuilder();
            for (Exercicio e : lista) {
                if (e.equals(atual)) marcas.append(amarelo("▶"));
                else marcas.append(curso.feito(e) ? verde("✓") : apagado("·"));
            }
            System.out.printf("  %-18s %3d a %-3d  %s%n", topico,
                    lista.getFirst().numero(), lista.getLast().numero(), marcas);
        }
        System.out.println();
    }

    static void listaCompleta(Curso curso) {
        for (String topico : curso.topicos()) {
            System.out.println(negrito(topico));
            for (Exercicio e : curso.doTopico(topico)) {
                String marca = curso.feito(e) ? verde("✓") : apagado("·");
                System.out.printf("  %s %3d  %s%n", marca, e.numero(), e.titulo());
            }
        }
        System.out.println();
        System.out.println("Feitos: " + curso.totalFeitos() + "/" + curso.exercicios().size());
    }

    static void fim() {
        System.out.println(verde(negrito("Você terminou todos os exercícios. Parabéns!")));
    }

    static String caminho(Path arquivo) {
        Path aqui = Path.of("").toAbsolutePath();
        return arquivo.startsWith(aqui) ? aqui.relativize(arquivo).toString() : arquivo.toString();
    }
}
