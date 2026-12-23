// Exercício 54: De texto para número
//
// "10" entre aspas é texto, e não número. Integer.parseInt(texto) converte
// um texto em int.

void main() {
    String a = "10";
    String b = "20";
    int soma = Integer.parseInt(a) + Integer.parseInt(b);

    Teste.igual("soma", soma, 30);
}
