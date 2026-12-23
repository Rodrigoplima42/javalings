// Exercício 92: throw
//
// Você também pode lançar exceções quando recebe algo que não faz sentido:
//   throw new IllegalArgumentException("explicação");
//
// Sacar mais do que o saldo deve lançar uma IllegalArgumentException.

void main() {
    Teste.igual("sacar(100, 30)", sacar(100, 30), 70);
    Teste.lanca("sacar(100, 500)", IllegalArgumentException.class, () -> sacar(100, 500));
}

int sacar(int saldo, int valor) {
    if (valor > saldo) {
        throw new IllegalArgumentException("Saldo insuficiente");
    }
    return saldo - valor;
}
