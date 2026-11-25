package backend;

import java.util.Locale;
import java.util.regex.Pattern;

final class Validacao {
    private static final Pattern EMAIL = Pattern.compile("[^\\s@]+@[^\\s@]+\\.[^\\s@]+");

    private Validacao() {
    }

    static String texto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("Preencha o campo «" + campo + "».");
        }
        return valor.strip();
    }

    static String email(String valor) {
        String email = texto(valor, "email").toLowerCase(Locale.ROOT);
        if (!EMAIL.matcher(email).matches()) {
            throw new IllegalArgumentException("Introduza um email válido.");
        }
        return email;
    }
}
