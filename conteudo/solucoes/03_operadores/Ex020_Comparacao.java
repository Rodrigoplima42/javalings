// Exercício 20: Comparando valores
//
// Comparações devolvem true ou false:
//   ==  igual        !=  diferente
//   >   maior        >=  maior ou igual
//   <   menor        <=  menor ou igual

void main() {
    int idade = 18;
    boolean maiorDeIdade = idade >= 18;
    boolean diferenteDe20 = idade != 20;

    Teste.igual("quem tem 18 é maior de idade", maiorDeIdade, true);
    Teste.igual("18 é diferente de 20", diferenteDe20, true);
}
