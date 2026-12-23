// Exercício 46: Juntando textos
//
// O + junta textos. As contas andam da esquerda para a direita: assim que
// aparece uma String, tudo o que vem depois é colado como texto.

void main() {
    int cafe = 10;
    int bolo = 20;
    String conta = "Total: " + (cafe + bolo);

    Teste.igual("conta", conta, "Total: 30");
}
