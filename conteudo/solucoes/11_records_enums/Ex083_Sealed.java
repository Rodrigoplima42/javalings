// Exercício 83: sealed e switch por tipo
//
// Uma interface sealed diz exatamente quais tipos podem implementá-la. Com
// isso, um switch pode escolher pelo tipo do objeto, e o Java confere se
// você tratou todos.

void main() {
    Teste.igual("area do quadrado", area(new Quadrado(3)), 9);
    Teste.igual("area do retângulo", area(new Retangulo(2, 5)), 10);
}

sealed interface Forma permits Quadrado, Retangulo {}

record Quadrado(int lado) implements Forma {}

record Retangulo(int base, int altura) implements Forma {}

int area(Forma forma) {
    return switch (forma) {
        case Quadrado q -> q.lado() * q.lado();
        case Retangulo r -> r.base() * r.altura();
    };
}
