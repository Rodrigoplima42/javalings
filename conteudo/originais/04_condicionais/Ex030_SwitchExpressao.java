// Exercício 30: switch com seta
//
// A forma moderna do switch usa setas, não precisa de break e devolve um
// valor. Por isso, precisa ter resposta para qualquer valor possível: o
// default cobre todos os que sobrarem.

void main() {
    Teste.igual("diasNoMes(\"fevereiro\")", diasNoMes("fevereiro"), 28);
    Teste.igual("diasNoMes(\"junho\")", diasNoMes("junho"), 30);
    Teste.igual("diasNoMes(\"janeiro\")", diasNoMes("janeiro"), 31);
}

int diasNoMes(String mes) {
    return switch (mes) {
        case "fevereiro" -> 28;
        case "abril", "junho", "setembro", "novembro" -> 30;
        // TODO: e os outros meses?
    };
}
