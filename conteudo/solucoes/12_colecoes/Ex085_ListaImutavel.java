// Exercício 85: Listas que não mudam
//
// List.of cria uma lista que não pode ser alterada. Para ter uma lista que
// muda, crie um ArrayList. Dá para fazer isso a partir de outra lista:
//   new ArrayList<>(outraLista)

void main() {
    List<String> frutas = new ArrayList<>(List.of("maçã", "uva"));
    frutas.add("manga");

    Teste.igual("frutas", frutas, List.of("maçã", "uva", "manga"));
}
