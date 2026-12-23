// Exercício 27: As chaves do if
//
// Sem chaves, o if controla apenas a instrução seguinte. O recuo das linhas
// ajuda a ler, mas o Java não liga para ele.

void main() {
    Teste.igual("precoFinal(50, true)", precoFinal(50, true), 40);
    Teste.igual("precoFinal(50, false)", precoFinal(50, false), 50);
}

int precoFinal(int preco, boolean temCupom) {
    if (temCupom) {
        IO.println("Cupom aplicado!");
        preco = preco - 10;
    }
    return preco;
}
