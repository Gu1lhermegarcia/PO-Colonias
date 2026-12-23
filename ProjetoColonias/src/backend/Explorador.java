package backend;

// O explorador usa apenas os dados comuns aos habitantes.
public class Explorador extends Habitante {
    private static final long serialVersionUID = 1L;

    public Explorador(String nome, String email, String password, String profissao) {
        super(nome, email, password, profissao);
    }

    public String getTipo() {
        return "Explorador";
    }
}
