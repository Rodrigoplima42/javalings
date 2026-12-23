// Exercício 37: Um laço dentro do outro
//
// Para cada volta do laço de fora, o laço de dentro roda inteiro. O de fora
// cuida das linhas, e o de dentro, das estrelas de cada linha.
//
// Saída esperada:
//   *
//   **
//   ***
//   ****

void main() {
    for (int linha = 1; linha <= 4; linha++) {
        for (int estrela = 1; estrela <= 4; estrela++) {
            IO.print("*");
        }
        // TODO: passe para a próxima linha
    }
}
