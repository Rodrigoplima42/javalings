// Exercício 87: Conjuntos
//
// Um Set é uma coleção sem itens repetidos: adicionar um valor que já está
// lá não muda nada. O tipo mais usado é o HashSet.

void main() {
    String[] visitas = {"ana", "bia", "ana", "caio", "bia"};
    List<String> visitantes = new ArrayList<>();

    for (String nome : visitas) {
        visitantes.add(nome);
    }

    Teste.igual("visitantes diferentes", visitantes.size(), 3);
}
