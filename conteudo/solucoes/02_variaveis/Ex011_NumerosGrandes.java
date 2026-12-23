// Exercício 11: Números grandes
//
// Um int vai até cerca de 2 bilhões. Para números inteiros maiores, use
// long e coloque a letra L no fim do número. O _ serve só para facilitar a
// leitura: 1_000 é igual a 1000.

void main() {
    long populacao = 8_000_000_000L;

    Teste.igual("populacao", populacao, 8_000_000_000L);
}
