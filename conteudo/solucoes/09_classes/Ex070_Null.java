// Exercício 70: null
//
// null quer dizer "nenhum objeto". Um atributo de tipo objeto começa como
// null, e chamar um método em null derruba o programa com a famosa
// NullPointerException.
//
// Faça o método devolver 0 quando a pessoa não tiver apelido.

class Ex070_Null {
    void main() {
        Amigo semApelido = new Amigo();
        Amigo comApelido = new Amigo();
        comApelido.apelido = "Zé";

        Teste.igual("com apelido", tamanhoDoApelido(comApelido), 2);
        Teste.igual("sem apelido", tamanhoDoApelido(semApelido), 0);
    }

    int tamanhoDoApelido(Amigo amigo) {
        if (amigo.apelido == null) {
            return 0;
        }
        return amigo.apelido.length();
    }
}

class Amigo {
    String apelido;
}
