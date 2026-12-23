// Exercício 79: record
//
// Um record é uma classe curta, feita só para guardar dados. O Java cria
// sozinho o construtor, um método para ler cada campo, o toString e o equals.
//   record Nome(Tipo campo1, Tipo campo2) {}
//
// Troque a classe por um record. (Aqui voltamos à forma curta do main: os
// tipos podem ficar no mesmo arquivo, logo abaixo.)

void main() {
    Ponto a = new Ponto(1, 2);
    Ponto b = new Ponto(1, 2);

    Teste.igual("a.x()", a.x(), 1);
    Teste.igual("a.equals(b)", a.equals(b), true);
}

class Ponto {
    int x;
    int y;
}
