// Exercício 23: if
//
// O if executa um bloco só quando a condição é verdadeira. A condição fica
// sempre entre parênteses.

void main() {
    int idade = 16;
    String resposta = "não pode votar";

    if (idade >= 16) {
        resposta = "pode votar";
    }

    Teste.igual("resposta", resposta, "pode votar");
}
