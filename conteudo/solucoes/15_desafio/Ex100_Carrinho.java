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
        return preco * quantidade;
    }
}

class Carrinho {
    private final List<Item> itens = new ArrayList<>();

    void adicionar(Item item) {
        if (item.quantidade() < 1) {
            throw new IllegalArgumentException("Quantidade inválida: " + item.quantidade());
        }
        itens.add(item);
    }

    double total() {
        double total = 0;
        for (Item item : itens) {
            total += item.subtotal();
        }
        return total;
    }

    /** Nomes dos itens com subtotal maior que o valor, na ordem em que entraram. */
    List<String> nomesAcimaDe(double valor) {
        return itens.stream()
                .filter(item -> item.subtotal() > valor)
                .map(Item::nome)
                .toList();
    }
}
