package javalings;

import java.io.IOException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/**
 * Lê teclas uma a uma, sem esperar o Enter. Onde não há stty (Windows, entrada redirecionada),
 * cai para o modo linha: a tecla vale depois do Enter.
 */
final class Terminal implements AutoCloseable {
    static final int FIM = -1;
    static final int ESC = 27;
    static final int ENTER = '\n';

    private static final boolean INTERATIVO = System.console() != null && System.console().isTerminal();
    private static final boolean COM_COR = INTERATIVO && System.getenv("NO_COLOR") == null;

    private final BlockingQueue<Integer> teclas = new LinkedBlockingQueue<>();
    private final String configuracaoOriginal;
    private final Thread restaurador = new Thread(this::restaurar);

    Terminal() {
        String original = INTERATIVO ? stty("-g") : null;
        boolean ativou = original != null && stty("-icanon", "-echo", "min", "1", "time", "0") != null;
        configuracaoOriginal = ativou ? original : null;
        Runtime.getRuntime().addShutdownHook(restaurador); // cobre também o Ctrl+C
        Thread.ofPlatform().daemon().start(this::lerTeclas);
    }

    boolean teclaDireta() {
        return configuracaoOriginal != null;
    }

    /** A próxima tecla, ou null se nada foi apertado nesse tempo. */
    Integer tecla(long milissegundos) throws InterruptedException {
        return teclas.poll(milissegundos, TimeUnit.MILLISECONDS);
    }

    int tecla() throws InterruptedException {
        int tecla = teclas.take();
        if (tecla == FIM) teclas.add(FIM); // quem chamou volta ao menu, que também precisa saber do fim
        return tecla;
    }

    void limpar() {
        if (INTERATIVO) System.out.print("\033[H\033[2J\033[3J");
    }

    private void lerTeclas() {
        try {
            int b;
            while ((b = System.in.read()) != -1) {
                if (b == ESC && System.in.available() > 0) {
                    // Setas e afins chegam como ESC + letras, que não podem valer como comandos.
                    while (System.in.available() > 0) System.in.read();
                } else {
                    teclas.add(b);
                }
            }
        } catch (IOException e) {
            // Sem teclado não há o que fazer além de encerrar.
        }
        teclas.add(FIM);
    }

    private static String stty(String... argumentos) {
        try {
            var comando = new String[argumentos.length + 1];
            comando[0] = "stty";
            System.arraycopy(argumentos, 0, comando, 1, argumentos.length);
            Process p = new ProcessBuilder(comando).redirectInput(ProcessBuilder.Redirect.INHERIT).start();
            String saida = new String(p.getInputStream().readAllBytes()).strip();
            return p.waitFor() == 0 ? saida : null;
        } catch (IOException e) {
            return null;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return null;
        }
    }

    private void restaurar() {
        if (configuracaoOriginal != null) stty(configuracaoOriginal);
    }

    @Override
    public void close() {
        Runtime.getRuntime().removeShutdownHook(restaurador);
        restaurar();
    }

    static String verde(String s) { return cor("32", s); }
    static String vermelho(String s) { return cor("31", s); }
    static String amarelo(String s) { return cor("33", s); }
    static String magenta(String s) { return cor("35", s); }
    static String ciano(String s) { return cor("36", s); }
    static String negrito(String s) { return cor("1", s); }
    static String apagado(String s) { return cor("2", s); }

    private static String cor(String codigo, String s) {
        return COM_COR ? "\033[" + codigo + "m" + s + "\033[0m" : s;
    }
}
