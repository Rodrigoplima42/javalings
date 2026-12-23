package javalings;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/** Explica em português, sem jargão, os erros mais comuns do javac e as exceções mais comuns. */
final class Explicador {
    private Explicador() {}

    private static final String NOME_DESCONHECIDO = """
            O Java não conhece esse nome. Causas comuns: foi digitado diferente (maiúsculas e
            minúsculas contam), nunca foi declarado, só existe dentro de outro bloco { } ou não
            faz parte desse tipo de objeto.""";
    private static final String ARGUMENTOS_ERRADOS = """
            O método ou construtor existe, mas não com esses argumentos. Compare a quantidade,
            a ordem e os tipos do que você passou com o que ele pede.""";
    private static final String OPERADOR_ERRADO = """
            Esse operador não funciona com esses tipos. Confira se é o operador certo e de que
            tipo é cada lado.""";
    private static final String NAO_COBRE_TUDO = """
            Um switch que devolve valor precisa ter resposta para todos os casos possíveis.
            Algum ficou de fora: adicione o que falta ou um default.""";
    private static final String FALTOU_SIMBOLO = """
            O compilador esperava outro símbolo nesse ponto. Olhe um pouco antes de onde ele
            aponta: costuma faltar ou sobrar algo como ; ) } ou um nome.""";
    private static final String FORA_DE_LUGAR = """
            O compilador esperava um valor ou o começo de uma instrução e achou algo que não
            encaixa. Procure um símbolo trocado ou sobrando ali perto.""";

    private static final Map<String, String> COMPILADOR = Map.ofEntries(
            Map.entry("expected", FALTOU_SIMBOLO),
            Map.entry("expected2", FALTOU_SIMBOLO),
            Map.entry("expected3", FALTOU_SIMBOLO),
            Map.entry("expected4", FALTOU_SIMBOLO),
            Map.entry("illegal.start.of.expr", FORA_DE_LUGAR),
            Map.entry("illegal.start.of.type", FORA_DE_LUGAR),
            Map.entry("illegal.start.of.stmt", FORA_DE_LUGAR),
            Map.entry("not.stmt", """
                    Isso sozinho não faz nada, então não vale como instrução. Uma instrução precisa
                    agir: atribuir um valor, chamar um método, declarar uma variável..."""),
            Map.entry("premature.eof", """
                    O arquivo acabou antes da hora. Quase sempre falta fechar uma chave }."""),
            Map.entry("cant.resolve", NOME_DESCONHECIDO),
            Map.entry("cant.resolve.location", NOME_DESCONHECIDO),
            Map.entry("cant.resolve.args", NOME_DESCONHECIDO),
            Map.entry("cant.resolve.location.args", NOME_DESCONHECIDO),
            Map.entry("doesnt.exist", """
                    O Java leu o que vem antes do ponto como nome de pacote e não achou esse pacote.
                    Confira a grafia: nomes de classe começam com letra maiúscula."""),
            Map.entry("prob.found.req", """
                    Os tipos não combinam: um valor de um tipo foi parar onde o Java esperava outro.
                    A mensagem diz primeiro o tipo que chegou e depois o tipo esperado."""),
            Map.entry("type.found.req", """
                    Aqui não cabe esse tipo. Entre < > só entram tipos de objeto, e não primitivos
                    como int ou double."""),
            Map.entry("var.might.not.have.been.initialized", """
                    A variável foi declarada, mas pode chegar a essa linha sem nenhum valor. O Java
                    não inventa um valor inicial para variáveis locais."""),
            Map.entry("already.defined", """
                    Já existe algo com esse nome neste mesmo lugar. Para mudar o valor de uma
                    variável, não repita o tipo."""),
            Map.entry("cant.assign.val.to.var", """
                    Essa variável é final: recebe um valor uma vez e nunca mais muda."""),
            Map.entry("int.number.too.large", """
                    O número não cabe em um int, que vai até cerca de 2 bilhões. Um número escrito
                    sem sufixo é sempre lido como int."""),
            Map.entry("cant.infer.local.var.type", """
                    Com var, o Java descobre o tipo olhando o valor. Sem um valor na mesma linha,
                    ele não tem de onde tirar o tipo."""),
            Map.entry("unclosed.str.lit", """
                    Um texto entre aspas comuns precisa abrir e fechar na mesma linha."""),
            Map.entry("unclosed.char.lit", """
                    Aspas simples guardam exatamente um caractere. Para textos, use aspas duplas."""),
            Map.entry("illegal.esc.char", """
                    Dentro de um texto, a barra invertida começa um código especial, como \\n. Essa
                    combinação não existe."""),
            Map.entry("missing.ret.stmt", """
                    O método prometeu devolver um valor, mas há um caminho que chega ao fim sem
                    passar por um return."""),
            Map.entry("unreachable.stmt", """
                    Essa linha nunca seria executada: algo antes dela, como um return, já encerra
                    o caminho."""),
            Map.entry("void.not.allowed.here", """
                    Você está usando o resultado de um método que é void, ou seja, que não devolve
                    nada."""),
            Map.entry("invalid.meth.decl.ret.type.req", """
                    Falta dizer o que o método devolve antes do nome dele. Se não devolve nada,
                    é void."""),
            Map.entry("cant.apply.symbol", ARGUMENTOS_ERRADOS),
            Map.entry("cant.apply.symbols", ARGUMENTOS_ERRADOS),
            Map.entry("cant.apply.diamond.1", """
                    O Java não conseguiu montar esse tipo genérico. Veja se a classe declara
                    mesmo um parâmetro de tipo, como em Classe<T>."""),
            Map.entry("wrong.number.type.args", """
                    A quantidade de tipos entre < > não bate com a que a classe declara."""),
            Map.entry("cant.apply.type.args", """
                    Você passou um tipo entre < >, mas essa classe não declara nenhum parâmetro
                    de tipo."""),
            Map.entry("operator.cant.be.applied", OPERADOR_ERRADO),
            Map.entry("operator.cant.be.applied.1", OPERADOR_ERRADO),
            Map.entry("incomparable.types", OPERADOR_ERRADO),
            Map.entry("report.access", """
                    Esse membro é private: só o código da própria classe pode usá-lo. Procure um
                    método da classe que faça o que você quer."""),
            Map.entry("non-static.cant.be.ref", """
                    Isso pertence a cada objeto, mas está sendo usado sem objeto nenhum. Ou chame
                    por um objeto, ou declare como static."""),
            Map.entry("does.not.override.abstract", """
                    A classe prometeu ter um método (por causa do extends ou do implements), mas
                    ainda não o escreveu."""),
            Map.entry("abstract.cant.be.instantiated", """
                    Uma classe abstrata ou interface é um molde incompleto: não dá para usar new
                    nela, só em uma classe que a complete."""),
            Map.entry("method.does.not.override.superclass", """
                    O @Override avisa que o método substitui um herdado, mas não há nenhum com esse
                    nome e esses parâmetros. Costuma ser erro de digitação."""),
            Map.entry("override.weaker.access", """
                    Todo método de interface é público, e a sua versão não pode ser mais restrita
                    do que isso."""),
            Map.entry("not.exhaustive", NAO_COBRE_TUDO),
            Map.entry("not.exhaustive.statement", NAO_COBRE_TUDO),
            Map.entry("unreported.exception.need.to.catch.or.throw", """
                    Isso pode lançar uma exceção que o Java obriga você a tratar: capture com
                    try/catch ou avise na assinatura do método com throws."""),
            Map.entry("try.without.catch.finally.or.resource.decls", """
                    Um try sozinho não serve para nada: ele precisa de um catch, de um finally ou
                    de um recurso entre parênteses."""),
            Map.entry("cant.ref.non.effectively.final.var", """
                    Uma lambda só pode usar variáveis de fora que nunca mudam de valor. Essa muda."""),
            Map.entry("foreach.not.applicable.to.type", """
                    O for (x : coisa) só percorre arrays e coleções, e isso não é nenhum dos dois."""),
            Map.entry("else.without.if", """
                    Esse else ficou sem par. Veja se as chaves do if fecham no lugar certo."""),
            Map.entry("class.public.should.be.in.file", """
                    Uma classe pública precisa ter o mesmo nome do arquivo."""));

    private static final Map<String, String> EXCECOES = new LinkedHashMap<>();

    static {
        EXCECOES.put("NullPointerException", """
                Você usou uma variável que vale null, ou seja, que não aponta para objeto nenhum.
                A mensagem diz qual foi.""");
        EXCECOES.put("IndexOutOfBoundsException", """
                Você pediu uma posição que não existe. As posições começam em 0, então a última
                é o tamanho menos 1.""");
        EXCECOES.put("StackOverflowError", """
                Um método ficou chamando a si mesmo sem parar até acabar a memória da pilha.""");
        EXCECOES.put("NumberFormatException", """
                O programa tentou converter para número um texto que não é um número.""");
        EXCECOES.put("IllegalFormatConversionException", """
                Um código da formatação não combina com o valor: %d é para inteiros, %s para textos.""");
        EXCECOES.put("UnsupportedOperationException", """
                Esse objeto não aceita a operação. O caso típico é tentar mudar uma lista imutável.""");
        EXCECOES.put("ConcurrentModificationException", """
                A lista foi alterada enquanto um for a percorria.""");
        EXCECOES.put("NoSuchElementException", """
                Você pediu um elemento de onde não havia nenhum.""");
        EXCECOES.put("ClassCastException", """
                O objeto não é do tipo para o qual você tentou convertê-lo.""");
        EXCECOES.put("ArithmeticException", """
                Conta impossível. Quase sempre é uma divisão inteira por zero.""");
        EXCECOES.put("OutOfMemoryError", """
                A memória acabou. Costuma ser uma lista que cresce dentro de um laço sem fim.""");
    }

    static Optional<String> explicar(Resultado resultado) {
        return switch (resultado) {
            case Resultado.NaoCompila(var erros) -> explicar(erros.getFirst());
            case Resultado.Falhou(var saida) -> EXCECOES.entrySet().stream()
                    .filter(e -> saida.contains(e.getKey()))
                    .map(Map.Entry::getValue)
                    .findFirst();
            case Resultado.NaoTerminou _ -> Optional.of("""
                    O programa não parou sozinho e precisei encerrá-lo. Procure um laço cuja
                    condição nunca fica falsa.""");
            case Resultado.Passou _, Resultado.SaidaDiferente _ -> Optional.empty();
        };
    }

    static Optional<String> explicar(Resultado.Erro erro) {
        if (erro.mensagem().equals("';' expected")) {
            return Optional.of("""
                    O Java esperava que a instrução acabasse nesse ponto. Quase sempre falta um
                    ponto e vírgula. Se não for isso, há algo na linha que não é código Java.""");
        }
        return Optional.ofNullable(COMPILADOR.get(erro.codigo()));
    }
}
