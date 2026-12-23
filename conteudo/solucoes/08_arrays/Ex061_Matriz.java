// Exercício 61: Array de arrays
//
// Uma matriz é um array em que cada item é outro array. matriz.length é o
// número de linhas, e matriz[linha].length é o número de colunas da linha.

void main() {
    int[][] matriz = {
        {1, 2, 3},
        {4, 5, 6}
    };

    Teste.igual("somaTudo(matriz)", somaTudo(matriz), 21);
}

int somaTudo(int[][] matriz) {
    int soma = 0;
    for (int linha = 0; linha < matriz.length; linha++) {
        for (int coluna = 0; coluna < matriz[linha].length; coluna++) {
            soma += matriz[linha][coluna];
        }
    }
    return soma;
}
