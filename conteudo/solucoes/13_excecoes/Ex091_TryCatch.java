// Exercício 91: try e catch
//
// Quando algo dá errado, o Java lança uma exceção. Se ninguém a captura, o
// programa para. Com try e catch, você decide o que fazer:
//   try {
//       ...
//   } catch (TipoDaExcecao e) {
//       ...
//   }
//
// Faça o método devolver -1 quando o texto não for um número.

void main() {
    Teste.igual("converter(\"42\")", converter("42"), 42);
    Teste.igual("converter(\"abc\")", converter("abc"), -1);
}

int converter(String texto) {
    try {
        return Integer.parseInt(texto);
    } catch (NumberFormatException e) {
        return -1;
    }
}
