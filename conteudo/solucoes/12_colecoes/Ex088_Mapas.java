// Exercício 88: Mapas
//
// Um Map liga uma chave a um valor, como um dicionário. put guarda, get
// busca, e get devolve null quando a chave não existe. Para receber outro
// valor nesse caso, use getOrDefault(chave, valorPadrao).

void main() {
    String[] frutas = {"uva", "maçã", "uva", "uva"};
    Map<String, Integer> contagem = new HashMap<>();

    for (String fruta : frutas) {
        int atual = contagem.getOrDefault(fruta, 0);
        contagem.put(fruta, atual + 1);
    }

    Teste.igual("contagem de uva", contagem.get("uva"), 3);
    Teste.igual("contagem de maçã", contagem.get("maçã"), 1);
}
