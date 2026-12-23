// Exercício 64: Métodos do objeto
//
// Métodos de uma classe trabalham com os atributos do objeto que os chamou.

class Ex064_MetodosDoObjeto {
    void main() {
        Contador contador = new Contador();
        contador.incrementar();
        contador.incrementar();
        contador.incrementar();

        Teste.igual("contador.valor", contador.valor, 3);
    }
}

class Contador {
    int valor;

    void incrementar() {
        // TODO: some 1 ao valor deste contador
    }
}
