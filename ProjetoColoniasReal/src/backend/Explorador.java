package backend;

public class Explorador extends Habitante {

    public Explorador(String nome, String email, String password, String profissao) throws DadosInvalidosException {
        super(nome, email, password, profissao);
    }

    @Override
    public String getTipo() {
        return "Explorador";
    }
}
