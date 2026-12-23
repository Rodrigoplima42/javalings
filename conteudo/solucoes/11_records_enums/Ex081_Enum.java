// Exercício 81: enum
//
// Um enum é um tipo com uma lista fixa de valores possíveis. Você se refere
// a eles pelo nome do enum: Tamanho.PEQUENO.

void main() {
    Tamanho pedido = Tamanho.GRANDE;

    Teste.igual("pedido", pedido, Tamanho.valueOf("GRANDE"));
    Teste.igual("quantidade de tamanhos", Tamanho.values().length, 3);
}

enum Tamanho {
    PEQUENO, MEDIO, GRANDE
}
