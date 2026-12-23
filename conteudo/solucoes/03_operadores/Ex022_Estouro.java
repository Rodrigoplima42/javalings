// Exercício 22: Quando o número não cabe
//
// Se uma conta entre ints passa do maior int possível, o Java não avisa: o
// número dá a volta e fica negativo. Isso se chama overflow. Para evitar,
// faça a conta com long.

void main() {
    int maximo = Integer.MAX_VALUE;
    long proximo = maximo + 1L;

    Teste.igual("maximo + 1", proximo, 2_147_483_648L);
}
