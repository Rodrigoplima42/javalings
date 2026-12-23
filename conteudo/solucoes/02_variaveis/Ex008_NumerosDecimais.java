// Exercício 8: Números decimais
//
// int só guarda números inteiros. Para números com casas decimais, use
// double. No código, o separador decimal é o ponto, e não a vírgula.

void main() {
    double preco = 9.90;
    int quantidade = 3;

    Teste.igual("preco", preco, 9.90);
    Teste.igual("preco * quantidade", preco * quantidade, 29.70);
}
