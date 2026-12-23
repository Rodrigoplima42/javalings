// Exercício 35: break e continue
//
// break encerra o laço inteiro. continue pula só para a próxima volta.
//
// O programa deve somar os ímpares até 10: 1 + 3 + 5 + 7 + 9.

void main() {
    int soma = 0;

    for (int i = 1; i <= 100; i++) {
        if (i > 10) {
            continue; // passou de 10: chega
        }
        if (i % 2 == 0) {
            break; // é par: vai para o próximo número
        }
        soma += i;
    }

    Teste.igual("soma", soma, 25);
}
