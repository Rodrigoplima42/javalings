// Exercício 95: Lambda
//
// Uma lambda é uma função curta que você guarda em uma variável ou passa
// para um método:
//   parametro -> resultado
//
// Function<Integer, Integer> é uma função que recebe e devolve um inteiro.

void main() {
    Function<Integer, Integer> dobro = n => n * 2;

    Teste.igual("dobro.apply(21)", dobro.apply(21), 42);
}
