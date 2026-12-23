// Exercício 80: Records não mudam
//
// Os campos de um record são finais. Para "mudar" um valor, crie um record
// novo, copiando do antigo o que continua igual.

void main() {
    Ponto ponto = new Ponto(1, 2);
    ponto = new Ponto(10, ponto.y());

    Teste.igual("ponto.x()", ponto.x(), 10);
    Teste.igual("ponto.y()", ponto.y(), 2);
}

record Ponto(int x, int y) {}
