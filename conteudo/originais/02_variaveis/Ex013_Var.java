// Exercício 13: var
//
// Com var, você não escreve o tipo: o Java descobre sozinho a partir do
// valor. O tipo continua existindo e não muda depois.

void main() {
    var ano = 1995;
    var linguagem;
    linguagem = "Java";

    Teste.igual("ano", ano, 1995);
    Teste.igual("linguagem", linguagem, "Java");
}
