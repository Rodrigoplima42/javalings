// Exercício 99: Optional
//
// Uma busca pode não achar nada. Em vez de null, ela devolve um Optional: uma
// caixa que pode estar vazia. get() falha se estiver; orElse(valor) devolve
// o valor que você escolher.

void main() {
    Teste.igual("buscar(\"b\")", buscar("b"), "bia");
    Teste.igual("buscar(\"z\")", buscar("z"), "ninguém");
}

String buscar(String inicio) {
    List<String> nomes = List.of("ana", "bia", "caio");

    Optional<String> achado = nomes.stream()
            .filter(nome -> nome.startsWith(inicio))
            .findFirst();

    return achado.orElse("ninguém");
}
