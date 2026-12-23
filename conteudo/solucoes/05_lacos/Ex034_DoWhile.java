// Exercício 34: do while
//
// O while testa a condição antes da primeira volta. O do while testa depois,
// então o bloco sempre roda pelo menos uma vez:
//   do {
//       ...
//   } while (condição);
//
// Aqui, a pessoa precisa tentar a senha ao menos uma vez.

void main() {
    int tentativas = 0;
    boolean errou = false;

    do {
        tentativas++;
    } while (errou);

    Teste.igual("tentativas", tentativas, 1);
}
