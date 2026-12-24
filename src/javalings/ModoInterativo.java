package javalings;

import static javalings.Terminal.amarelo;
import static javalings.Terminal.apagado;
import static javalings.Terminal.negrito;

import java.io.IOException;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.Optional;
import java.util.function.IntPredicate;

/** Observa o arquivo do exercício atual, reavalia a cada vez que é salvo e responde às teclas. */
final class ModoInterativo {
    private static final int INTERVALO_MS = 200;
    private static final int ESTABILIZAR_MS = 40;

    private final Curso curso;
    private final Executor executor;
    private final Terminal terminal;

    private Exercicio atual;
    private Resultado resultado;
    private byte[] conteudo;
    private int dicasVisiveis;
    private boolean confirmandoRecomeco;
    private boolean naTeoria;
    private String aviso = "";

    ModoInterativo(Curso curso, Executor executor, Terminal terminal) {
        this.curso = curso;
        this.executor = executor;
        this.terminal = terminal;
    }

    void rodar(Exercicio inicial) throws IOException, InterruptedException {
        irPara(inicial);
        while (true) {
            Integer tecla = terminal.tecla(INTERVALO_MS);
            if (tecla == null) {
                if (arquivoMudou()) avaliar();
            } else if (!tratar(tecla)) {
                return;
            }
        }
    }

    /** Devolve false quando é hora de sair. */
    private boolean tratar(int tecla) throws IOException, InterruptedException {
        boolean confirmou = confirmandoRecomeco && Character.toLowerCase(tecla) == 'r';
        boolean estavaNaTeoria = naTeoria;
        if (tecla != Terminal.ENTER) {
            confirmandoRecomeco = false;
            naTeoria = false;
            aviso = "";
        }
        switch (Character.toLowerCase(tecla)) {
            case 'd' -> {
                if (dicasVisiveis == atual.dicas().size()) aviso = "Essas são todas as dicas deste exercício.";
                else dicasVisiveis++;
                desenhar();
            }
            case 'e' -> {
                naTeoria = !estavaNaTeoria;
                desenhar();
            }
            case 'n' -> {
                if (passou()) return avancar();
                aviso = "Este ainda não passou. Para deixar para depois, aperte p.";
                desenhar();
            }
            case 'p' -> {
                return avancar();
            }
            case 'l' -> escolherNoMapa();
            case 'r' -> {
                if (confirmou) {
                    curso.recomecar(atual);
                    irPara(atual);
                } else {
                    confirmandoRecomeco = true;
                    aviso = "Isso apaga o que você escreveu neste exercício. Aperte r de novo para confirmar.";
                    desenhar();
                }
            }
            case 't' -> confirmarRecomecoDeTudo();
            case 's', 'q', Terminal.FIM -> {
                return false;
            }
            default -> naTeoria = estavaNaTeoria; // a tela continua como está
        }
        return true;
    }

    private boolean avancar() throws IOException, InterruptedException {
        var proximo = curso.proximoPendente(atual);
        if (proximo.isEmpty()) {
            System.out.println();
            Tela.fim();
            return false;
        }
        irPara(proximo.get());
        return true;
    }

    private void irPara(Exercicio exercicio) throws IOException, InterruptedException {
        atual = exercicio;
        dicasVisiveis = 0;
        avaliar();
    }

    private void avaliar() throws IOException, InterruptedException {
        aviso = "";
        confirmandoRecomeco = false;
        naTeoria = false;
        terminal.limpar();
        Tela.cabecalho(curso, atual);
        System.out.println(apagado("Compilando..."));
        conteudo = Files.readAllBytes(atual.arquivo());
        resultado = executor.avaliar(atual, atual.arquivo());
        if (passou()) curso.marcarFeito(atual);
        desenhar();
    }

    private boolean passou() {
        return resultado instanceof Resultado.Passou;
    }

    private void desenhar() {
        terminal.limpar();
        Tela.cabecalho(curso, atual);
        if (naTeoria) Tela.teoria(atual);
        else desenharResultado();
        if (!aviso.isEmpty()) {
            System.out.println();
            System.out.println(amarelo(aviso));
        }
        System.out.println();
        System.out.println(botoes());
    }

    private void desenharResultado() {
        Tela.resultado(resultado);
        if (passou()) Tela.solucao(atual);
        if (dicasVisiveis > 0) Tela.dicas(atual, resultado, dicasVisiveis);
    }

    /** Em duas linhas, para caber em 80 colunas: as do exercício e as do curso. */
    private String botoes() {
        String dica = dicasVisiveis == 0 ? "dica" : "mais dica";
        String seguir = passou() ? botao("n", "próximo") : botao("p", "pular");
        String linhas = botao("d", dica) + botao("e", naTeoria ? "voltar" : "teoria") + seguir + "\n"
                + botao("l", "lista") + botao("r", "recomeçar") + botao("t", "resetar tudo") + botao("s", "sair");
        return terminal.teclaDireta() ? linhas : linhas + apagado("(tecla + Enter)");
    }

    private static String botao(String tecla, String nome) {
        return negrito("[" + tecla + "]") + " " + nome + "  ";
    }

    private void escolherNoMapa() throws IOException, InterruptedException {
        terminal.limpar();
        Tela.mapa(curso, atual);
        System.out.print("Número do exercício + Enter para ir, ou só Enter para voltar: ");
        System.out.flush();

        String numero = digitar(3, tecla -> tecla >= '0' && tecla <= '9').orElse("");
        var destino = numero.isEmpty()
                ? Optional.<Exercicio>empty()
                : curso.porNumero(Integer.parseInt(numero));
        if (destino.isPresent()) {
            irPara(destino.get());
        } else {
            if (!numero.isEmpty()) aviso = "Não existe o exercício " + numero + ".";
            desenhar();
        }
    }

    /** Pede a palavra inteira, e não só uma tecla, porque apaga o trabalho do curso todo. */
    private void confirmarRecomecoDeTudo() throws IOException, InterruptedException {
        terminal.limpar();
        Tela.mapa(curso, atual);
        System.out.println(amarelo("""
                Isso apaga o que você escreveu em TODOS os exercícios e volta ao primeiro.
                Não dá para desfazer."""));
        System.out.println();
        System.out.print("Digite sim + Enter para confirmar, ou só Enter para voltar: ");
        System.out.flush();

        String resposta = digitar(3, tecla -> Character.toLowerCase(tecla) >= 'a' && Character.toLowerCase(tecla) <= 'z').orElse("");
        if (resposta.equalsIgnoreCase("sim")) {
            curso.recomecarTudo();
            irPara(curso.exercicios().getFirst());
        } else {
            desenhar();
        }
    }

    /** O que foi digitado até o Enter, só com as teclas aceitas, ou vazio se a pessoa desistiu com Esc. */
    private Optional<String> digitar(int limite, IntPredicate aceita) throws InterruptedException {
        if (!terminal.teclaDireta()) terminal.tecla(); // o Enter que veio junto com a tecla do menu

        var digitado = new StringBuilder();
        while (true) {
            int tecla = terminal.tecla();
            if (tecla == Terminal.ENTER) return Optional.of(digitado.toString());
            if (tecla == Terminal.ESC || tecla == Terminal.FIM) return Optional.empty();
            if ((tecla == 127 || tecla == '\b') && !digitado.isEmpty()) {
                digitado.setLength(digitado.length() - 1);
                ecoar("\b \b");
            } else if (digitado.length() < limite && aceita.test(tecla)) {
                digitado.append((char) tecla);
                ecoar(String.valueOf((char) tecla));
            }
        }
    }

    private void ecoar(String texto) {
        if (terminal.teclaDireta()) {
            System.out.print(texto);
            System.out.flush();
        }
    }

    /** Compara o conteúdo, e não a data, para não reavaliar quando nada mudou de fato. */
    private boolean arquivoMudou() throws InterruptedException {
        byte[] lido = lerOuNulo();
        if (lido == null || Arrays.equals(lido, conteudo)) return false;
        // O editor pode estar no meio da gravação: espera o conteúdo parar de mudar.
        while (true) {
            Thread.sleep(ESTABILIZAR_MS);
            byte[] denovo = lerOuNulo();
            if (denovo != null && Arrays.equals(lido, denovo)) return true;
            lido = denovo;
        }
    }

    /** Null se o arquivo sumiu por um instante, como quando o editor salva trocando o arquivo. */
    private byte[] lerOuNulo() {
        try {
            return Files.readAllBytes(atual.arquivo());
        } catch (IOException e) {
            return null;
        }
    }
}
