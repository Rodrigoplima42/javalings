// Exercício 72: extends
//
// Com extends, uma classe herda os atributos e métodos de outra. Um gato é
// um animal, então pode aproveitar o que Animal já tem.

class Ex072_Extends {
    void main() {
        Gato gato = new Gato();
        gato.nome = "Mingau";

        Teste.igual("gato.apresentar()", gato.apresentar(), "Eu sou Mingau");
    }
}

class Animal {
    String nome;

    String apresentar() {
        return "Eu sou " + nome;
    }
}

class Gato extends Animal {
}
