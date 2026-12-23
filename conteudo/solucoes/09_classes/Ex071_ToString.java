// Exercício 71: toString
//
// Quando um objeto vira texto, o Java chama o método toString dele. Se você
// não escrever um, sai algo como Ponto@1b6d3586.
//
// Saída esperada:
//   Posição: (3, 4)

class Ex071_ToString {
    void main() {
        Ponto ponto = new Ponto(3, 4);
        IO.println("Posição: " + ponto);
    }
}

class Ponto {
    int x;
    int y;

    Ponto(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
