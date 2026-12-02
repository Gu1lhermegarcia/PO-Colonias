package backend;

public abstract class Habitante extends Utilizador {

    private String profissao;
    private Colonia colonia;

    public Habitante(String nome, String email, String password, String profissao) {
        super(nome, email, password);
        this.profissao = profissao;
    }

    public String getProfissao() {
        return profissao;
    }

    public void setProfissao(String profissao) {
        this.profissao = profissao;
    }

    public Colonia getColonia() {
        return colonia;
    }

    public void setColonia(Colonia colonia) {
        this.colonia = colonia;
    }

    public String toString() {
        return super.toString() + " - " + getTipo() + ", " + profissao;
    }
}
