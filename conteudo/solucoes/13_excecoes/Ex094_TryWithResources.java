// Exercício 94: Fechando sozinho
//
// Arquivos e conexões precisam ser fechados depois do uso. Quando você põe
// um recurso entre parênteses no try, o Java chama close() no final, mesmo
// que algo dê errado:
//   try (recurso) {
//       ...
//   }

void main() {
    var porta = new Porta();

    try (porta) {
        porta.atravessar();
    }

    Teste.igual("porta.aberta", porta.aberta, false);
}

class Porta implements AutoCloseable {
    boolean aberta = true;

    void atravessar() {
        IO.println("Passando...");
    }

    @Override
    public void close() {
        aberta = false;
    }
}
