// Exercício 39: Parâmetros
//
// Parâmetros são os valores que o método recebe. Cada um precisa ter tipo e
// nome, como em uma declaração de variável.

void main() {
    Teste.igual("dobro(4)", dobro(4), 8);
    Teste.igual("dobro(-3)", dobro(-3), -6);
}

int dobro(int numero) {
    return numero * 2;
}
