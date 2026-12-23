package frontend;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

// Leitura comum aos menus de texto.
public class Consola {
    private static final Scanner sc = new Scanner(System.in);

    // Repete a leitura até receber um número inteiro.
    static int lerInt(String msg) {
        while (true) {
            System.out.print(msg);
            String linha = sc.nextLine();
            try {
                return Integer.parseInt(linha.trim());
            } catch (NumberFormatException e) {
                System.out.println("Tem de ser um numero");
            }
        }
    }

    static LocalDate lerData(String msg) {
        while (true) {
            try {
                return LocalDate.parse(lerTexto(msg));
            } catch (DateTimeParseException e) {
                System.out.println("Data invalida. Use AAAA-MM-DD");
            }
        }
    }

    static String lerTexto(String msg) {
        while (true) {
            System.out.print(msg);
            String texto = sc.nextLine().trim();
            if (!texto.isEmpty()) return texto;
            System.out.println("Campo obrigatorio");
        }
    }
}
