package frontend;

import java.io.BufferedReader;
import java.io.Console;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStreamReader;

final class Entrada {
    private final Console consola = System.console();
    private final BufferedReader leitor = new BufferedReader(new InputStreamReader(System.in));

    String texto(String pedido) throws IOException {
        String valor;
        if (consola == null) {
            System.out.print(pedido);
            System.out.flush();
            valor = leitor.readLine();
        } else {
            valor = consola.readLine("%s", pedido);
        }
        if (valor == null) {
            throw new EOFException();
        }
        return valor.strip();
    }

    char[] palavraPasse() throws IOException {
        if (consola != null) {
            char[] valor = consola.readPassword("Palavra-passe: ");
            if (valor == null) {
                throw new EOFException();
            }
            return valor;
        }
        System.out.print("Palavra-passe: ");
        System.out.flush();
        String valor = leitor.readLine();
        if (valor == null) {
            throw new EOFException();
        }
        return valor.toCharArray();
    }

    int numero(String pedido) throws IOException {
        try {
            return Integer.parseInt(texto(pedido));
        } catch (NumberFormatException erro) {
            throw new IllegalArgumentException("Introduza um número inteiro.");
        }
    }

    String editar(String campo, String atual) throws IOException {
        String novo = texto(campo + " [" + atual + "]: ");
        return novo.isEmpty() ? atual : novo;
    }

    boolean confirmaRemocao(String nome) throws IOException {
        String resposta = texto("Remover «" + nome + "»? [s/N] ");
        return resposta.equalsIgnoreCase("s") || resposta.equalsIgnoreCase("sim");
    }
}
