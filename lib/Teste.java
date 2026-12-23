import java.util.Arrays;
import java.util.Objects;

/** Verificações usadas pelos exercícios. A primeira que falha encerra o programa. */
public final class Teste {
    private Teste() {}

    public interface Acao {
        void rodar() throws Throwable;
    }

    /** Passa se o valor obtido for igual ao esperado. */
    public static void igual(String descricao, Object obtido, Object esperado) {
        if (saoIguais(obtido, esperado)) {
            passou(descricao);
        } else {
            falhou(descricao, mostrar(esperado), mostrar(obtido));
        }
    }

    /** Passa se a ação lançar uma exceção do tipo indicado. */
    public static void lanca(String descricao, Class<? extends Throwable> tipo, Acao acao) {
        try {
            acao.rodar();
        } catch (Throwable t) {
            if (tipo.isInstance(t)) {
                passou(descricao);
            } else {
                falhou(descricao, "lançar " + tipo.getSimpleName(), "lançou " + t);
            }
            return;
        }
        falhou(descricao, "lançar " + tipo.getSimpleName(), "nenhuma exceção");
    }

    private static boolean saoIguais(Object a, Object b) {
        if (a instanceof Number x && b instanceof Number y) {
            return ehDecimal(x) || ehDecimal(y)
                    ? Math.abs(x.doubleValue() - y.doubleValue()) < 1e-9
                    : x.longValue() == y.longValue();
        }
        return Objects.deepEquals(a, b);
    }

    private static boolean ehDecimal(Number n) {
        return n instanceof Double || n instanceof Float;
    }

    private static String mostrar(Object valor) {
        if (valor instanceof String s) return '"' + s.replace("\n", "\\n") + '"';
        if (valor instanceof Character c) return "'" + c + "'";
        if (valor != null && valor.getClass().isArray()) {
            String texto = Arrays.deepToString(new Object[] {valor});
            return texto.substring(1, texto.length() - 1);
        }
        return String.valueOf(valor);
    }

    private static void passou(String descricao) {
        System.out.println("✓ " + descricao);
    }

    private static void falhou(String descricao, String esperado, String obtido) {
        System.out.println("✗ " + descricao);
        System.out.println("    esperado: " + esperado);
        System.out.println("    obtido:   " + obtido);
        System.exit(1);
    }
}
