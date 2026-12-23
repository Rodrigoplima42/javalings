// Exercício 10: Constantes
//
// Uma variável final recebe um valor e nunca mais muda. Por convenção, o
// nome de uma constante é escrito em maiúsculas.
//
// Mantenha o final e faça PI já nascer com o valor certo.

void main() {
    final double PI = 3;
    PI = 3.14159;

    Teste.igual("PI", PI, 3.14159);
}
