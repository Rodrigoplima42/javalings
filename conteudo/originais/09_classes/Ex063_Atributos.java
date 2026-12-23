// Exercício 63: Atributos
//
// Os atributos são as variáveis de cada objeto. Eles são declarados dentro
// da classe, fora dos métodos.

class Ex063_Atributos {
    void main() {
        Livro livro = new Livro();
        livro.titulo = "Dom Casmurro";
        livro.paginas = 256;

        Teste.igual("livro.titulo", livro.titulo, "Dom Casmurro");
        Teste.igual("livro.paginas", livro.paginas, 256);
    }
}

class Livro {
    String titulo;
    // TODO: declare o atributo que falta
}
