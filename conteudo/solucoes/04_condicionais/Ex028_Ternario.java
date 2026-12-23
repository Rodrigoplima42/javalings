// Exercício 28: O operador ternário
//
// O ternário escolhe entre dois valores em uma linha só:
//   condição ? valorSeVerdadeiro : valorSeFalso

void main() {
    Teste.igual("situacao(100)", situacao(100), "positivo");
    Teste.igual("situacao(-5)", situacao(-5), "negativo");
}

String situacao(int saldo) {
    return saldo >= 0 ? "positivo" : "negativo";
}
