// Exercício 74: @Override
//
// Uma classe filha pode trocar um método herdado por uma versão própria. O
// @Override pede ao Java que confira se o método existe mesmo na mãe.

class Ex074_Override {
    void main() {
        Animal animal = new Vaca();

        Teste.igual("animal.fazerSom()", animal.fazerSom(), "Muuu");
    }
}

class Animal {
    String fazerSom() {
        return "...";
    }
}

class Vaca extends Animal {
    @Override
    String fazersom() {
        return "Muuu";
    }
}
