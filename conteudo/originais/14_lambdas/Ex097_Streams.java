// Exercício 97: Streams
//
// Uma stream passa os itens de uma coleção por uma sequência de passos:
//   filter  mantém só os itens que atendem à condição
//   map     transforma cada item
//   toList  junta o resultado em uma lista
//
// Pegue os números pares e eleve cada um ao quadrado.

void main() {
    List<Integer> numeros = List.of(1, 2, 3, 4, 5, 6);

    List<Integer> resultado = numeros.stream()
            .filter(n -> n % 2 == 0)
            // TODO: transforme cada n em n * n
            .toList();

    Teste.igual("resultado", resultado, List.of(4, 16, 36));
}
