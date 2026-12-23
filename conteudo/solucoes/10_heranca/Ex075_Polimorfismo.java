// Exercício 75: Polimorfismo
//
// Uma variável do tipo da mãe pode guardar qualquer filha. Na hora de chamar
// um método, vale a versão do objeto que está lá dentro.
//
// O método coro deveria aceitar qualquer mistura de animais.

class Ex075_Polimorfismo {
    void main() {
        Animal[] sitio = {new Pato(), new Porco(), new Pato()};

        Teste.igual("coro(sitio)", coro(sitio), "Quá! Oinc! Quá! ");
    }

    String coro(Animal[] animais) {
        String sons = "";
        for (Animal animal : animais) {
            sons += animal.som() + "! ";
        }
        return sons;
    }
}

class Animal {
    String som() {
        return "...";
    }
}

class Pato extends Animal {
    @Override
    String som() {
        return "Quá";
    }
}

class Porco extends Animal {
    @Override
    String som() {
        return "Oinc";
    }
}
