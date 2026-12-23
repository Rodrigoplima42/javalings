// Exercício 43: O método recebe uma cópia
//
// Quando você passa um int para um método, ele recebe uma cópia. Mudar a
// cópia não muda a variável de quem chamou. Para aproveitar o resultado,
// devolva-o com return e guarde-o.

void main() {
    int pontos = 5;
    pontos = somarDez(pontos);

    Teste.igual("pontos", pontos, 15);
}

int somarDez(int valor) {
    valor = valor + 10;
    return valor;
}
