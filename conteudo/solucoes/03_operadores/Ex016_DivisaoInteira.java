// Exercício 16: Divisão inteira
//
// Quando os dois lados da divisão são inteiros, o resultado também é: o
// Java joga fora o que vem depois da vírgula. Basta um dos lados ser
// decimal para a conta sair com casas decimais.

void main() {
    double metade = 7 / 2.0;

    Teste.igual("metade", metade, 3.5);
}
