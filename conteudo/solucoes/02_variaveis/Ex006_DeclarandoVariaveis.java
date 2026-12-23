// Exercício 6: Declarando variáveis
//
// Uma variável guarda um valor. Em Java, você diz o tipo dela ao criá-la:
//   int    para números inteiros
//   String para textos
//
// A partir daqui, muitos exercícios usam Teste.igual(descrição, valor,
// esperado) para conferir sua resposta. Não mexa nessas linhas.

void main() {
    int idade = 20;
    String nome = "Ana";

    Teste.igual("idade", idade, 20);
    Teste.igual("nome", nome, "Ana");
}
