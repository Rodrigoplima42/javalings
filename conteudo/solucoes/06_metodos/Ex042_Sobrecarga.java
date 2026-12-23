// Exercício 42: Mesmo nome, parâmetros diferentes
//
// Podem existir vários métodos com o mesmo nome, desde que os parâmetros
// sejam diferentes. O Java escolhe qual chamar pelos argumentos.
//
// Já existe area para quadrados. Crie outra para retângulos, que recebe
// base e altura.

void main() {
    Teste.igual("area(3)", area(3), 9);
    Teste.igual("area(3, 4)", area(3, 4), 12);
}

int area(int lado) {
    return lado * lado;
}

int area(int base, int altura) {
    return base * altura;
}
