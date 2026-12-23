// Exercício 51: Montando textos com formatted
//
// Em um texto com lacunas, formatted preenche cada uma na ordem:
//   %s para textos    %d para inteiros    %.2f para 2 casas decimais

void main() {
    String frase = "%d tem %s anos".formatted("Ana", 30);

    Teste.igual("frase", frase, "Ana tem 30 anos");
}
