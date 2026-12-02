package backend;

public class Cientista extends Habitante {

    private String areaCientifica;

    public Cientista(String nome, String email, String password, String profissao, String areaCientifica) throws DadosInvalidosException {
        super(nome, email, password, profissao);
        this.areaCientifica = areaCientifica;
    }

    public String getAreaCientifica() {
        return areaCientifica;
    }

    @Override
    public String getTipo() {
        return "Cientista";
    }

    @Override
    public String toString() {
        // TODO: incluir a área científica
        return super.toString();
    }
}
