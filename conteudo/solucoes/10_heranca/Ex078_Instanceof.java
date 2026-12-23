// Exercício 78: instanceof
//
// Todo objeto pode ser guardado em uma variável do tipo Object. Para usar os
// métodos do tipo verdadeiro, pergunte com instanceof e dê um nome:
//   if (coisa instanceof Tipo nome)

class Ex078_Instanceof {
    void main() {
        Teste.igual("descrever(\"oi\")", descrever("oi"), "texto com 2 letras");
        Teste.igual("descrever(42)", descrever(42), "outra coisa");
    }

    String descrever(Object coisa) {
        if (coisa instanceof String texto) {
            return "texto com " + texto.length() + " letras";
        }
        return "outra coisa";
    }
}
