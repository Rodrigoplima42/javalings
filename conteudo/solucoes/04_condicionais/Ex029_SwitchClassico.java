// Exercício 29: switch e break
//
// O switch pula para o case que tem o valor procurado. Na forma clássica,
// ele continua executando os cases seguintes até encontrar um break.

void main() {
    Teste.igual("diaDaSemana(1)", diaDaSemana(1), "domingo");
    Teste.igual("diaDaSemana(2)", diaDaSemana(2), "segunda");
    Teste.igual("diaDaSemana(9)", diaDaSemana(9), "outro dia");
}

String diaDaSemana(int dia) {
    String nome;
    switch (dia) {
        case 1:
            nome = "domingo";
            break;
        case 2:
            nome = "segunda";
            break;
        default:
            nome = "outro dia";
    }
    return nome;
}
