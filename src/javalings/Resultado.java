package javalings;

import java.util.List;

/** O que aconteceu ao compilar e rodar um exercício. */
sealed interface Resultado {

    record Passou(String saida) implements Resultado {}

    record NaoCompila(List<Erro> erros) implements Resultado {}

    /** Compilou, mas uma verificação falhou ou uma exceção derrubou o programa. */
    record Falhou(String saida) implements Resultado {}

    record SaidaDiferente(String esperada, String obtida) implements Resultado {}

    /** Não terminou sozinho: estourou o tempo ou imprimiu sem parar. */
    record NaoTerminou(String saida) implements Resultado {}

    /** Um erro do javac. O código (ex.: "cant.resolve") é estável, ao contrário da mensagem. */
    record Erro(String codigo, String mensagem, long linha, long coluna, String trecho) {}
}
