package backend;

public class Administrador extends Utilizador {

    public Administrador(String nome, String email, String password) {
        super(nome, email, password);
    }

    public String getTipo() {
        return "Administrador";
    }
}
