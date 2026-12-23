// Exercício 52: Textos de várias linhas
//
// Aspas comuns não podem atravessar linhas. Para textos longos, use três
// aspas: """ sozinhas no fim da linha para abrir e """ de novo para fechar.
// O recuo em comum das linhas é retirado.

void main() {
    String lista = """
        Compras:
        - café
        - pão""";

    Teste.igual("lista", lista, "Compras:\n- café\n- pão");
}
