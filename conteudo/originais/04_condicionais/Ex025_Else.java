// Exercício 25: else
//
// O else roda quando a condição do if é falsa.
//
// parOuImpar é um método: recebe um número e devolve um texto com return.
// Métodos são assunto do capítulo 06; por enquanto, mexa só dentro dele.

void main() {
    Teste.igual("parOuImpar(4)", parOuImpar(4), "par");
    Teste.igual("parOuImpar(7)", parOuImpar(7), "ímpar");
}

String parOuImpar(int numero) {
    if (numero % 2 == 0) {
        return "par";
    }
    // TODO: devolva "ímpar" nos outros casos
}
