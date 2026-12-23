// Exercício 57: Percorrendo um array
//
// Para passar por todas as posições, use um for de 0 até antes de length.

void main() {
    int[] numeros = {4, 8, 15};
    int soma = 0;

    for (int i = 0; i <= numeros.length; i++) {
        soma += numeros[i];
    }

    Teste.igual("soma", soma, 27);
}
