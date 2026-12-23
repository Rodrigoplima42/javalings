// Exercício 53: StringBuilder
//
// Para montar um texto aos poucos, use StringBuilder: append acrescenta um
// pedaço, e toString devolve o texto pronto.
//
// Complete o método para que ele inverta o texto.

void main() {
    Teste.igual("inverter(\"amor\")", inverter("amor"), "roma");
}

String inverter(String texto) {
    var resultado = new StringBuilder();
    for (int i = texto.length() - 1; i >= 0; i--) {
        resultado.append(texto.charAt(i));
    }
    return resultado.toString();
}
