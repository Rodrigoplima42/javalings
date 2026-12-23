// Exercício 19: Somando e subtraindo um
//
// x++ e ++x somam 1 a x. A diferença é o valor que a expressão devolve: x++
// devolve o valor antigo, ++x devolve o novo.
//
// Para mudar uma variável a partir dela mesma, use x += 2, x -= 1 etc.

void main() {
    int a = 5;
    int b = ++a;

    int vidas = 3;
    vidas -= 1;

    Teste.igual("a", a, 6);
    Teste.igual("b", b, 6);
    Teste.igual("vidas", vidas, 2);
}
