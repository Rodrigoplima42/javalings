// Exercício 90: Tipos genéricos
//
// Uma classe genérica funciona com qualquer tipo. A letra entre < > depois
// do nome é um lugar reservado: quem usa a classe escolhe o tipo real.

void main() {
    Caixa<String> texto = new Caixa<>("oi");
    Caixa<Integer> numero = new Caixa<>(42);

    Teste.igual("texto.abrir()", texto.abrir(), "oi");
    Teste.igual("numero.abrir()", numero.abrir(), 42);
}

class Caixa<T> {
    T conteudo;

    Caixa(T conteudo) {
        this.conteudo = conteudo;
    }

    T abrir() {
        return conteudo;
    }
}
