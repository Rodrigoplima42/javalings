// Exercício 69: static
//
// Um atributo comum existe uma vez em cada objeto. Um atributo static existe
// uma vez só, na classe, e todos os objetos o compartilham.

class Ex069_Static {
    void main() {
        new Robo();
        new Robo();
        new Robo();

        Teste.igual("Robo.total", Robo.total, 3);
    }
}

class Robo {
    static int total = 0;

    Robo() {
        total++;
    }
}
