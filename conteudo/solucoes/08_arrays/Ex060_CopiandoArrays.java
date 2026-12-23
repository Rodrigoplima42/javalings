// Exercício 60: Copiando arrays
//
// Uma variável de array guarda uma referência, não os valores. Com b = a,
// as duas variáveis apontam para o mesmo array, e o que muda em uma aparece
// na outra. O método clone() cria uma cópia de verdade.

void main() {
    int[] original = {1, 2, 3};
    int[] copia = original.clone();
    copia[0] = 99;

    Teste.igual("copia[0]", copia[0], 99);
    Teste.igual("original[0]", original[0], 1);
}
