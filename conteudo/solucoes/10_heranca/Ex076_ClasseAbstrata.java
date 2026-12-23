// Exercício 76: Classe abstrata
//
// Um método abstract não tem corpo: a classe mãe só diz que ele existe. Cada
// filha é obrigada a escrever o seu.

class Ex076_ClasseAbstrata {
    void main() {
        Forma forma = new Quadrado(5);

        Teste.igual("forma.area()", forma.area(), 25);
    }
}

abstract class Forma {
    abstract int area();
}

class Quadrado extends Forma {
    int lado;

    Quadrado(int lado) {
        this.lado = lado;
    }

    @Override
    int area() {
        return lado * lado;
    }
}
