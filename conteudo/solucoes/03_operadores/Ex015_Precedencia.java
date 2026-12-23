// Exercício 15: Ordem das contas
//
// Como na matemática, * e / são calculados antes de + e -. Parênteses mudam
// essa ordem.

void main() {
    double nota1 = 8.0;
    double nota2 = 6.0;
    double media = (nota1 + nota2) / 2;

    Teste.igual("media", media, 7.0);
}
