// Exercício 84: Listas
//
// Uma List cresce conforme você adiciona itens com add. O tipo dos itens vai
// entre < >, e ali só entram tipos de objeto. Cada tipo primitivo tem o seu:
//   int -> Integer    double -> Double    boolean -> Boolean

void main() {
    List<Integer> numeros = new ArrayList<>();
    numeros.add(10);
    numeros.add(20);

    Teste.igual("numeros.size()", numeros.size(), 2);
    Teste.igual("numeros.get(0)", numeros.get(0), 10);
}
