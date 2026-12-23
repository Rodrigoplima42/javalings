// Exercício 58: for each
//
// Quando você só quer os valores, e não as posições, há uma forma mais curta
// de for:
//   for (Tipo item : colecao)
//
// Saída esperada:
//   Oi, Ana
//   Oi, Bia
//   Oi, Caio

void main() {
    String[] nomes = {"Ana", "Bia", "Caio"};

    for (String nome in nomes) {
        IO.println("Oi, " + nome);
    }
}
