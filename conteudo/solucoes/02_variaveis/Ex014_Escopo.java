// Exercício 14: Escopo
//
// Uma variável só existe dentro das chaves { } em que foi declarada. Quando
// o bloco termina, ela deixa de existir.
//
// Faça mensagem existir também depois do bloco. Mantenha as chaves.

void main() {
    String mensagem;
    {
        mensagem = "escrita dentro do bloco";
    }

    Teste.igual("mensagem", mensagem, "escrita dentro do bloco");
}
