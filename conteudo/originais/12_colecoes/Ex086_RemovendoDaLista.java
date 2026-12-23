// Exercício 86: Removendo durante o for
//
// Remover itens de uma lista enquanto um for each a percorre causa erro. Uma
// saída simples é montar outra lista só com o que você quer manter.

void main() {
    List<Integer> numeros = new ArrayList<>(List.of(5, -1, 8, -3, 2));
    List<Integer> positivos = new ArrayList<>();

    for (Integer n : numeros) {
        if (n < 0) {
            numeros.remove(n);
        }
    }

    Teste.igual("positivos", positivos, List.of(5, 8, 2));
}
