// Exercício 56: Posições do array
//
// As posições de um array começam em 0. A última é length - 1.

void main() {
    String[] cores = {"azul", "verde", "roxo"};
    String primeira = cores[0];
    String ultima = cores[cores.length - 1];

    Teste.igual("primeira", primeira, "azul");
    Teste.igual("ultima", ultima, "roxo");
}
