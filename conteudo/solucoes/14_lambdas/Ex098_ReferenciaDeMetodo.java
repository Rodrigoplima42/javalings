// Exercício 98: Referência de método
//
// Quando a lambda só chama um método que já existe, dá para encurtar:
//   texto -> texto.length()    vira    String::length

void main() {
    List<String> nomes = List.of("ana", "bia");

    List<String> maiusculas = nomes.stream()
            .map(String::toUpperCase)
            .toList();

    Teste.igual("maiusculas", maiusculas, List.of("ANA", "BIA"));
}
