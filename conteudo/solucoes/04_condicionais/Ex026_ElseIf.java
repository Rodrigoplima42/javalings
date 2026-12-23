// Exercício 26: else if
//
// Em uma sequência de else if, o Java testa as condições de cima para baixo
// e para na primeira que for verdadeira. A ordem importa!
//
//   9 ou mais: "A"    7 ou mais: "B"    5 ou mais: "C"    menos: "D"

void main() {
    Teste.igual("conceito(10)", conceito(10), "A");
    Teste.igual("conceito(8)", conceito(8), "B");
    Teste.igual("conceito(5)", conceito(5), "C");
    Teste.igual("conceito(2)", conceito(2), "D");
}

String conceito(int nota) {
    if (nota >= 9) {
        return "A";
    } else if (nota >= 7) {
        return "B";
    } else if (nota >= 5) {
        return "C";
    } else {
        return "D";
    }
}
