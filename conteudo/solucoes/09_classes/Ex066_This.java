// Exercício 66: this
//
// Quando um parâmetro tem o mesmo nome de um atributo, o nome sozinho se
// refere ao parâmetro. this.nome é o atributo do objeto.

class Ex066_This {
    void main() {
        Pessoa pessoa = new Pessoa("Ana");

        Teste.igual("pessoa.nome", pessoa.nome, "Ana");
    }
}

class Pessoa {
    String nome;

    Pessoa(String nome) {
        this.nome = nome;
    }
}
