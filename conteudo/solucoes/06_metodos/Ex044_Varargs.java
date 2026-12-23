// Exercício 44: Quantidade variável de argumentos
//
// Com três pontos depois do tipo, o método aceita qualquer quantidade de
// argumentos, até nenhum. Dentro dele, dá para percorrer todos com
//   for (int n : numeros)

void main() {
    Teste.igual("soma()", soma(), 0);
    Teste.igual("soma(7)", soma(7), 7);
    Teste.igual("soma(1, 2, 3)", soma(1, 2, 3), 6);
}

int soma(int... numeros) {
    int total = 0;
    for (int n : numeros) {
        total += n;
    }
    return total;
}
