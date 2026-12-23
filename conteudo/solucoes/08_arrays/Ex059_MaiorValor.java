// Exercício 59: O maior valor
//
// Para achar o maior, guarde um candidato e troque-o sempre que aparecer um
// valor maior. Cuidado com o candidato inicial!

void main() {
    Teste.igual("maior de 3, 9, 4", maior(new int[] {3, 9, 4}), 9);
    Teste.igual("maior de -5, -2, -9", maior(new int[] {-5, -2, -9}), -2);
}

int maior(int[] numeros) {
    int maior = numeros[0];
    for (int n : numeros) {
        if (n > maior) {
            maior = n;
        }
    }
    return maior;
}
