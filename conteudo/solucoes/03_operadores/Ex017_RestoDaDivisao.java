// Exercício 17: Resto da divisão
//
// O operador % dá o resto de uma divisão inteira: 7 % 3 é 1, porque 7
// dividido por 3 dá 2 e sobra 1. Um número é par quando o resto por 2 é 0.

void main() {
    int sobra = 17 % 5;
    boolean dezEhPar = 10 % 2 == 0;

    Teste.igual("sobra de 17 por 5", sobra, 2);
    Teste.igual("10 é par", dezEhPar, true);
}
