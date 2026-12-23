// Exercício 49: Um caractere do texto
//
// texto.length() dá o tamanho, e texto.charAt(i) dá o caractere da posição
// i. As posições começam em 0: em "Java", o J está na 0 e o último a, na 3.

void main() {
    Teste.igual("ultimaLetra(\"casa\")", ultimaLetra("casa"), 'a');
    Teste.igual("ultimaLetra(\"sol\")", ultimaLetra("sol"), 'l');
}

char ultimaLetra(String texto) {
    return texto.charAt(texto.length() - 1);
}
