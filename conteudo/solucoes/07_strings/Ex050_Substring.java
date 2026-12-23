// Exercício 50: Um pedaço do texto
//
// texto.substring(inicio, fim) devolve o pedaço que vai de inicio até antes
// de fim. Sem o fim, vai até o final do texto.
//
// Separe o DDD (os dois primeiros dígitos) do resto do telefone.

void main() {
    String telefone = "11987654321";
    String ddd = telefone.substring(0, 2);
    String numero = telefone.substring(2);

    Teste.igual("ddd", ddd, "11");
    Teste.igual("numero", numero, "987654321");
}
