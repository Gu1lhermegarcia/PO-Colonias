package backend;

// Um gestor pode supervisionar várias missões.
public class GestorColonia extends Utilizador {
    private static final long serialVersionUID = 1L;

    public GestorColonia(String nome, String email, String password) {
        super(nome, email, password);
    }

    public String getTipo() {
        return "Gestor";
    }
}
