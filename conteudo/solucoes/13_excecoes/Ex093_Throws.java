// Exercício 93: throws
//
// Exceções que herdam de Exception são verificadas: o Java obriga você a
// capturá-las ou a avisar, com throws, que o método pode lançá-las:
//   int metodo() throws MinhaExcecao { ... }

void main() throws EstoqueVazio {
    Teste.igual("retirar(3)", retirar(3), 2);
    Teste.lanca("retirar(0)", EstoqueVazio.class, () -> retirar(0));
}

class EstoqueVazio extends Exception {}

int retirar(int estoque) throws EstoqueVazio {
    if (estoque == 0) {
        throw new EstoqueVazio();
    }
    return estoque - 1;
}
