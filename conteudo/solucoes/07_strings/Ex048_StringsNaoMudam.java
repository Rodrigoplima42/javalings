// Exercício 48: Strings não mudam
//
// Uma String nunca é alterada. Métodos como toUpperCase devolvem um texto
// novo e deixam o original como estava.

void main() {
    String nome = "ana";
    nome = nome.toUpperCase();

    Teste.igual("nome", nome, "ANA");
}
