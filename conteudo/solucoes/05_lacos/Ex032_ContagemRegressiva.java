// Exercício 32: Contagem regressiva
//
// Um for também pode andar para trás. A condição e o passo precisam
// combinar com a direção.
//
// Saída esperada:
//   3
//   2
//   1
//   Fogo!

void main() {
    for (int i = 3; i >= 1; i--) {
        IO.println(i);
    }
    IO.println("Fogo!");
}
