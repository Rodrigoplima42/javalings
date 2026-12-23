// Exercício 38: Criando um método
//
// Um método é um bloco de código com nome, que você chama quando quiser.
// Quando ele não devolve nada, o tipo é void:
//   void nome() {
//       ...
//   }
//
// Crie o método saudar, que está faltando.
//
// Saída esperada:
//   Bem-vindo!
//   Bem-vindo!

void main() {
    saudar();
    saudar();
}

void saudar() {
    IO.println("Bem-vindo!");
}
