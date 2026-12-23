// Exercício 41: Depois do return
//
// O return encerra o método na hora. Nada depois dele, no mesmo caminho, é
// executado, e o Java trata isso como erro.
//
// O valor absoluto é o número sem o sinal: o de -3 é 3.

void main() {
    Teste.igual("absoluto(-3)", absoluto(-3), 3);
    Teste.igual("absoluto(8)", absoluto(8), 8);
}

int absoluto(int numero) {
    return numero;
    if (numero < 0) {
        return -numero;
    }
}
