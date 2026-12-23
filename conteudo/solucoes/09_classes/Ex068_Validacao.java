// Exercício 68: Protegendo o objeto
//
// A vantagem de mudar atributos por métodos é poder recusar valores que não
// fazem sentido.
//
// Faça setIdade ignorar idades negativas.

class Ex068_Validacao {
    void main() {
        Aluno aluno = new Aluno();
        aluno.setIdade(20);
        aluno.setIdade(-5);

        Teste.igual("aluno.getIdade()", aluno.getIdade(), 20);
    }
}

class Aluno {
    private int idade;

    void setIdade(int idade) {
        if (idade >= 0) {
            this.idade = idade;
        }
    }

    int getIdade() {
        return idade;
    }
}
