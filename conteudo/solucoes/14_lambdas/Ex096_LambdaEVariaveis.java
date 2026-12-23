// Exercício 96: Lambdas e variáveis de fora
//
// Uma lambda pode ler variáveis de fora, desde que elas nunca mudem de
// valor. Por isso, ela não serve para acumular um total em uma variável
// local. Um for comum resolve.

void main() {
    List<Integer> numeros = List.of(1, 2, 3, 4);
    int total = 0;

    for (int n : numeros) {
        total += n;
    }

    Teste.igual("total", total, 10);
}
