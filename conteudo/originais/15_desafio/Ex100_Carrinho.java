// Exercício 100: Desafio final: carrinho de compras
//
// Último exercício! Ele junta records, listas, laços, exceções e streams.
// Complete os quatro TODOs. O Teste para no primeiro erro, então siga a
// ordem deles.

void main() {
    var carrinho = new Carrinho();
    carrinho.adicionar(new Item("café", 20.0, 2));
    carrinho.adicionar(new Item("pão", 1.5, 10));
    carrinho.adicionar(new Item("queijo", 45.0, 1));

    Teste.igual("subtotal de 2 cafés", new Item("café", 20.0, 2).subtotal(), 40.0);
    Teste.igual("total()", carrinho.total(), 100.0);
    Teste.lanca("quantidade zero", IllegalArgumentException.class,
            () -> carrinho.adicionar(new Item("uva", 9.0, 0)));
    Teste.igual("nomesAcimaDe(30)", carrinho.nomesAcimaDe(30), List.of("café", "queijo"));
}

record Item(String nome, double preco, int quantidade) {
    double subtotal() {
        // TODO 1: preço vezes quantidade
        return 0;
    }
}

class Carrinho {
    private final List<Item> itens = new ArrayList<>();

    void adicionar(Item item) {
        // TODO 3: lance IllegalArgumentException se a quantidade for menor que 1
        itens.add(item);
    }

    double total() {
        double total = 0;
        // TODO 2: some o subtotal de cada item
        return total;
    }

    /** Nomes dos itens com subtotal maior que o valor, na ordem em que entraram. */
    List<String> nomesAcimaDe(double valor) {
        // TODO 4: use uma stream com filter, map e toList
        return List.of();
    }
}
