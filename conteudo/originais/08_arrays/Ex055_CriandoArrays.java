// Exercício 55: Criando arrays
//
// Um array guarda vários valores do mesmo tipo, em um tamanho que não muda.
// Para criar um já preenchido, liste os valores entre chaves.

void main() {
    int[] notas = [7, 8, 9];

    Teste.igual("notas.length", notas.length, 3);
    Teste.igual("notas", notas, new int[] {7, 8, 9});
}
