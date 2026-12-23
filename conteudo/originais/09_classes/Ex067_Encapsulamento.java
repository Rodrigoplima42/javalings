// Exercício 67: private
//
// Um membro private só pode ser usado pela própria classe. Assim, quem está
// de fora só mexe no objeto pelos métodos que a classe oferece.
//
// Mantenha o saldo private.

class Ex067_Encapsulamento {
    void main() {
        Conta conta = new Conta();
        conta.saldo = conta.saldo + 50;

        Teste.igual("conta.getSaldo()", conta.getSaldo(), 50);
    }
}

class Conta {
    private int saldo;

    void depositar(int valor) {
        saldo += valor;
    }

    int getSaldo() {
        return saldo;
    }
}
