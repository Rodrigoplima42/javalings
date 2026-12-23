// Exercício 89: Ordenando uma lista
//
// Collections.sort ordena a própria lista que recebe. Ele não devolve uma
// lista nova.

void main() {
    List<Integer> numeros = new ArrayList<>(List.of(3, 1, 2));
    List<Integer> ordenados = Collections.sort(numeros);

    Teste.igual("numeros", numeros, List.of(1, 2, 3));
}
