package backend;

public class Explorador extends Habitante {

    public Explorador(String nome, String email, String password, String profissao) {
        super(nome, email, password, profissao);
    }

    public String getTipo() {
        return "Explorador";
    }
}
