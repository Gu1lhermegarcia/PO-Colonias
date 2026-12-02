package backend;

/** Gere colónias, habitantes e gestores. */
public class Administrador extends Utilizador {

    public Administrador(String nome, String email, String password) throws DadosInvalidosException {
        super(nome, email, password);
    }

    @Override
    public String getTipo() {
        return "Administrador";
    }
}
