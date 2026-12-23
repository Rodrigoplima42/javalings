// Exercício 36: Acumulando um total
//
// Para somar vários números, comece com uma variável em zero e vá
// acrescentando um valor a cada volta.

void main() {
    Teste.igual("somaAte(5)", somaAte(5), 15);
    Teste.igual("somaAte(100)", somaAte(100), 5050);
}

int somaAte(int n) {
    int soma = 0;
    for (int i = 1; i <= n; i++) {
        soma += i;
    }
    return soma;
}
