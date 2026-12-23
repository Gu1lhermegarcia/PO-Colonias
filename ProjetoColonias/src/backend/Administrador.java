package backend;

// Perfil responsável pela gestão de utilizadores e colónias.
public class Administrador extends Utilizador {
    private static final long serialVersionUID = 1L;

    public Administrador(String nome, String email, String password) {
        super(nome, email, password);
    }

    public String getTipo() {
        return "Administrador";
    }
}
