// Exercício 33: while
//
// O while repete enquanto a condição for verdadeira. Algo dentro do laço
// precisa mudar para que um dia ela fique falsa.
//
// Saída esperada:
//   volta 0
//   volta 1
//   volta 2

void main() {
    int contador = 0;

    while (contador < 3) {
        IO.println("volta " + contador);
        contador++;
    }
}
