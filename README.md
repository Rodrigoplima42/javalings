<p align="center">
  <img src="logo.svg" alt="javalings" width="480">
</p>

100 exercícios curtos para aprender o básico de Java. Cada um é um programa
quebrado ou incompleto: você conserta, salva e vê o resultado na hora.

> [!IMPORTANT]
> - **Tudo aqui foi gerado por IA:** o código, os exercícios, as soluções, as
>   dicas, a teoria, a logo e este texto, com o Claude Code, da Anthropic. Pode
>   haver erros.
> - **Só funciona em Linux.**
> - **Inspirado no [rustlings](https://github.com/rust-lang/rustlings)**, os exercícios
>   de Rust que deram origem à ideia. Este projeto não é oficial nem tem ligação
>   com ele.

Precisa do JDK 25 ou mais novo. Não há mais nada para instalar.

**Para ler ou imprimir:** a teoria deste curso também está em uma [apostila em PDF](https://github.com/Rodrigoplima42/buglings-curse/blob/main/pdf/apostila-java.pdf), com desenhos. A numeração é a mesma dos exercícios.

## Como usar

```sh
git clone https://github.com/Rodrigoplima42/javalings.git
cd javalings
./javalings
```

Deixe o programa aberto em um terminal e edite, no seu editor, o arquivo que
ele indicar dentro de `exercicios/`. A cada vez que você salva, ele compila e
roda de novo.

A pasta `exercicios/` é criada na primeira vez que você roda. Ela e o seu
progresso ficam só no seu computador: o git ignora os dois.

| Tecla | O que faz |
|-------|-----------|
| `d` | **Dica.** Explica em português o erro atual e mostra uma dica. Aperte de novo para a próxima, cada vez mais direta |
| `e` | **Teoria.** Explica o que está por trás do exercício, com outro exemplo e os enganos mais comuns. Aperte de novo para voltar |
| `n` | Vai para o próximo, depois que o exercício passa |
| `p` | Pula o exercício e deixa para depois |
| `l` | Mostra o progresso e permite ir para qualquer exercício |
| `r` | Recomeça o exercício do zero (pede confirmação) |
| `t` | Reseta tudo: devolve todos os exercícios ao original e zera o progresso (pede para digitar `sim`) |
| `s` | Sai. O progresso fica salvo |

Também há comandos avulsos, como `./javalings rodar 12`, `./javalings dica 12` e
`./javalings teoria 12`. Veja todos com `./javalings ajuda`.

## Temas

| Exercícios | Tema |
|-----------|------|
| 1 a 5 | Primeiros passos |
| 6 a 14 | Variáveis e tipos |
| 15 a 22 | Operadores |
| 23 a 30 | Condicionais |
| 31 a 37 | Laços |
| 38 a 45 | Métodos |
| 46 a 54 | Strings |
| 55 a 61 | Arrays |
| 62 a 71 | Classes e objetos |
| 72 a 78 | Herança e interfaces |
| 79 a 83 | Records, enums e tipos sealed |
| 84 a 90 | Coleções e genéricos |
| 91 a 94 | Exceções |
| 95 a 99 | Lambdas e streams |
| 100 | Desafio final |

## Como mexer no conteúdo

- `conteudo/originais`: os exercícios como o aluno os recebe. São copiados para
  `exercicios/`, e só o que ainda não existe lá é copiado.
- `conteudo/solucoes`: uma solução para cada exercício.
- `conteudo/dicas`: as dicas, da mais leve à mais direta, separadas por `~`.
- `conteudo/teoria`: a teoria de cada exercício. A primeira linha é o título, e as
  linhas recuadas com 4 espaços são código.
- `lib/Teste.java`: as verificações que os exercícios usam.
- `src/javalings/Explicador.java`: a explicação de cada erro do compilador.
- `src/javalings/Realce.java`: as cores dos exemplos de código da teoria.
- `logo.svg` e `icone.svg`: a logo, com e sem o nome.

A ordem é a do nome dos arquivos. Depois de mudar algo, rode
`./javalings validar`: ele confere se todo original falha, se toda solução passa,
se todo erro de compilação tem explicação e se nenhuma teoria está faltando.

## Licença

[MIT](LICENSE). Você pode usar, modificar e distribuir à vontade, mantendo o aviso
da licença. O projeto é entregue como está, sem nenhuma garantia, e o autor não
se responsabiliza por problemas causados pelo uso.
