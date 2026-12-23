// Exercício 82: enum no switch
//
// Como o Java conhece todos os valores de um enum, um switch com seta que
// trate todos eles dispensa o default. Se você esquecer algum, o programa
// não compila, o que é ótimo: o erro aparece antes de rodar.

void main() {
    Teste.igual("acao(VERDE)", acao(Semaforo.VERDE), "siga");
    Teste.igual("acao(AMARELO)", acao(Semaforo.AMARELO), "atenção");
    Teste.igual("acao(VERMELHO)", acao(Semaforo.VERMELHO), "pare");
}

enum Semaforo {
    VERDE, AMARELO, VERMELHO
}

String acao(Semaforo luz) {
    return switch (luz) {
        case VERDE -> "siga";
        case AMARELO -> "atenção";
        case VERMELHO -> "pare";
    };
}
