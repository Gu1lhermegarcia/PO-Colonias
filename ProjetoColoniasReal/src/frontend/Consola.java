package frontend;

import java.time.LocalDate;
import java.util.Scanner;

/** Única classe que lê do teclado. Repete a pergunta enquanto o input for inválido. */
public class Consola {

    private Scanner scanner;

    public Consola() {
        this.scanner = new Scanner(System.in);
    }

    public int lerInt(String pergunta) {
        // TODO
        return 0;
    }

    public String lerTexto(String pergunta) {
        // TODO
        return "";
    }

    public LocalDate lerData(String pergunta) {
        // TODO
        return null;
    }
}
