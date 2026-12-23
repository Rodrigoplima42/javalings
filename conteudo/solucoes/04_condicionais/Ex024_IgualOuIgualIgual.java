// Exercício 24: = ou ==
//
// Um = guarda um valor. Dois == comparam valores.

void main() {
    int sorteado = 7;
    boolean ganhou = false;

    if (sorteado == 7) {
        ganhou = true;
    }

    Teste.igual("ganhou", ganhou, true);
}
