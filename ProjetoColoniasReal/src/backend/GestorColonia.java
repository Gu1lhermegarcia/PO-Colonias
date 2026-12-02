package backend;

/** Supervisiona missões. O número de missões supervisionadas é calculado no SistemaColonias. */
public class GestorColonia extends Utilizador {

    public GestorColonia(String nome, String email, String password) throws DadosInvalidosException {
        super(nome, email, password);
    }

    @Override
    public String getTipo() {
        return "Gestor de colónia";
    }
}
