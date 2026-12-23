// Exercício 47: Comparando textos
//
// Com objetos, como String, o == pergunta se são o mesmo objeto na memória.
// Para saber se o conteúdo é igual, use a.equals(b).

void main() {
    String digitada = new String("java123");

    Teste.igual("senhaCorreta(\"java123\")", senhaCorreta(digitada), true);
    Teste.igual("senhaCorreta(\"outra\")", senhaCorreta("outra"), false);
}

boolean senhaCorreta(String senha) {
    return senha.equals("java123");
}
