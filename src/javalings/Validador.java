package javalings;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;

/** Para quem mexe no conteúdo: confere se todo original falha, toda solução passa e há dicas e teoria. */
final class Validador {
    private static final int MINIMO_DICAS = 2;

    private final Executor executor;

    Validador(Executor executor) {
        this.executor = executor;
    }

    boolean validar(List<Exercicio> exercicios) throws Exception {
        var tarefas = exercicios.stream().<Callable<List<String>>>map(e -> () -> problemas(e)).toList();
        int total = 0;
        try (var threads = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors())) {
            for (var futuro : threads.invokeAll(tarefas)) {
                for (String problema : futuro.get()) {
                    System.out.println("✗ " + problema);
                    total++;
                }
            }
        }
        System.out.println(exercicios.size() + " exercícios conferidos, " + total + " problema(s).");
        return total == 0;
    }

    private List<String> problemas(Exercicio e) throws Exception {
        var problemas = new ArrayList<String>();
        Resultado original = executor.avaliar(e, e.original());
        if (original instanceof Resultado.Passou) {
            problemas.add(e.nome() + ": o original já passa sem o aluno fazer nada");
        }
        if (original instanceof Resultado.NaoCompila(var erros) && Explicador.explicar(erros.getFirst()).isEmpty()) {
            problemas.add(e.nome() + ": falta explicar o erro " + erros.getFirst().codigo());
        }
        Resultado solucao = executor.avaliar(e, e.solucao());
        if (!(solucao instanceof Resultado.Passou)) {
            problemas.add(e.nome() + ": a solução não passa: " + solucao);
        }
        if (e.dicas().size() < MINIMO_DICAS) {
            problemas.add(e.nome() + ": tem menos de " + MINIMO_DICAS + " dicas");
        }
        if (e.teoria().isEmpty()) problemas.add(e.nome() + ": falta a teoria");
        return problemas;
    }
}
