package javalings;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Colore os exemplos de código da teoria, como um editor faria. */
final class Realce {
    // A ordem importa: dentro de um texto ou de um comentário, nada mais é colorido.
    private static final Pattern PARTES = Pattern.compile("""
            (?<texto>"{3}[\\s\\S]*?"{3}|"(?:\\\\.|[^"\\\\\\n])*"|'(?:\\\\.|[^'\\\\\\n])+')
            |(?<comentario>//.*)
            |(?<palavra>\\b(?:abstract|boolean|break|byte|case|catch|char|class|continue|default|do|double
                |else|enum|extends|false|final|finally|float|for|if|implements|import|instanceof|int
                |interface|long|new|null|package|permits|private|protected|public|record|return|sealed
                |short|static|super|switch|this|throw|throws|true|try|var|void|while|yield)\\b)
            |(?<tipo>\\b[A-Z]\\w*)
            |(?<numero>\\b\\d[\\d_]*(?:\\.\\d+)?L?\\b)
            |(?<anotacao>@\\w+)""", Pattern.COMMENTS | Pattern.UNICODE_CHARACTER_CLASS);

    private Realce() {}

    static String colorir(String codigo) {
        return PARTES.matcher(codigo).replaceAll(parte -> Matcher.quoteReplacement(cor((Matcher) parte)));
    }

    private static String cor(Matcher parte) {
        String s = parte.group();
        if (parte.group("comentario") != null) return Terminal.verde(s);
        if (parte.group("palavra") != null) return Terminal.magenta(s);
        if (parte.group("texto") != null || parte.group("numero") != null) return Terminal.amarelo(s);
        return Terminal.ciano(s);
    }
}
