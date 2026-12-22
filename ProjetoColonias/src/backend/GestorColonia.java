package backend;

public class GestorColonia extends Utilizador {

    public GestorColonia(String nome, String email, String password) {
        super(nome, email, password);
    }

    public String getTipo() {
        return "Gestor";
    }
}
