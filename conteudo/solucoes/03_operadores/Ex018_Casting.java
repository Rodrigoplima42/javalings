// Exercício 18: Convertendo tipos
//
// O Java não transforma um double em int sozinho, porque você perderia as
// casas decimais. Se é isso mesmo que você quer, peça a conversão com o
// tipo entre parênteses: (int) valor. Ela corta as casas, sem arredondar.

void main() {
    double preco = 19.99;
    int reais = (int) preco;

    Teste.igual("reais", reais, 19);
}
