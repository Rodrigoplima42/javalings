// Exercício 65: Construtor
//
// O construtor roda quando o objeto é criado. Tem o mesmo nome da classe e
// nenhum tipo de retorno. Se ele pede parâmetros, o new precisa passá-los.

class Ex065_Construtor {
    void main() {
        Produto caneta = new Produto("Caneta", 2.5);

        Teste.igual("caneta.nome", caneta.nome, "Caneta");
        Teste.igual("caneta.preco", caneta.preco, 2.5);
    }
}

class Produto {
    String nome;
    double preco;

    Produto(String umNome, double umPreco) {
        nome = umNome;
        preco = umPreco;
    }
}
