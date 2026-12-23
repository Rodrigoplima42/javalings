// Exercício 73: super
//
// Antes de montar a parte dela, a classe filha precisa montar a parte que
// herdou. Se o construtor da mãe pede argumentos, chame-o com super(...).

class Ex073_Super {
    void main() {
        Estudante ana = new Estudante("Ana", "Física");

        Teste.igual("ana.nome", ana.nome, "Ana");
        Teste.igual("ana.curso", ana.curso, "Física");
    }
}

class Pessoa {
    String nome;

    Pessoa(String nome) {
        this.nome = nome;
    }
}

class Estudante extends Pessoa {
    String curso;

    Estudante(String nome, String curso) {
        super(nome);
        this.curso = curso;
    }
}
