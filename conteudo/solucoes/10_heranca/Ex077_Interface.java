// Exercício 77: Interface
//
// Uma interface é uma lista de métodos que a classe promete ter. A classe
// diz isso com implements. Todo método de interface é público, e a versão da
// classe precisa ser declarada public.

class Ex077_Interface {
    void main() {
        Voador voador = new Aviao();

        Teste.igual("voador.voar()", voador.voar(), "Decolando");
    }
}

interface Voador {
    String voar();
}

class Aviao implements Voador {
    @Override
    public String voar() {
        return "Decolando";
    }
}
