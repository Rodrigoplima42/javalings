// Exercício 62: O primeiro objeto
//
// Uma classe é um molde, e um objeto é algo feito com ele. new cria o
// objeto, e o ponto acessa o que há dentro dele.
//
// Neste capítulo e no próximo, cada arquivo tem uma classe com o main, que
// leva o nome do arquivo, e as outras classes do exercício.

class Ex062_PrimeiroObjeto {
    void main() {
        Cachorro rex = new Cachorro();
        rex.nome = "Rex";

        Teste.igual("rex.nome", rex.nome, "Rex");
    }
}

class Cachorro {
    String nome;
}
