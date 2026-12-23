// Exercício 40: Devolvendo um valor
//
// O tipo antes do nome do método diz o que ele devolve. void quer dizer que
// ele não devolve nada.

void main() {
    Teste.igual("quadrado(5)", quadrado(5), 25);
}

void quadrado(int numero) {
    return numero * numero;
}
