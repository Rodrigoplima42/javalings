// Exercício 21: E, OU, NÃO
//
// Para combinar condições:
//   a && b  verdadeiro se as duas forem verdadeiras (E)
//   a || b  verdadeiro se pelo menos uma for verdadeira (OU)
//   !a      inverte (NÃO)

void main() {
    int idade = 20;
    boolean temCarteira = false;
    boolean sabado = true;
    boolean domingo = false;
    boolean chovendo = true;

    // Só dirige quem tem 18 anos E carteira.
    boolean podeDirigir = idade >= 18 && temCarteira;
    // É fim de semana no sábado OU no domingo.
    boolean fimDeSemana = sabado || domingo;
    // Dá praia quando NÃO está chovendo.
    boolean daPraia = !chovendo;

    Teste.igual("podeDirigir", podeDirigir, false);
    Teste.igual("fimDeSemana", fimDeSemana, true);
    Teste.igual("daPraia", daPraia, false);
}
