// Exercício 45: Um método que chama a si mesmo
//
// O fatorial de 4 é 4 * 3 * 2 * 1 = 24. Dá para ver isso como 4 * fatorial(3).
// Todo método recursivo precisa de um caso em que ele para de se chamar.

void main() {
    Teste.igual("fatorial(1)", fatorial(1), 1);
    Teste.igual("fatorial(4)", fatorial(4), 24);
}

int fatorial(int n) {
    if (n <= 1) {
        return 1;
    }
    return n * fatorial(n - 1);
}
