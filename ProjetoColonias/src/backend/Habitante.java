package backend;

// Dados comuns a cientistas, engenheiros e exploradores.
public abstract class Habitante extends Utilizador {
    private static final long serialVersionUID = 1L;

    private String profissao;
    private Colonia colonia;

    public Habitante(String nome, String email, String password, String profissao) {
        super(nome, email, password);
        setProfissao(profissao);
    }

    public String getProfissao() {
        return profissao;
    }

    public final void setProfissao(String profissao) {
        this.profissao = textoObrigatorio(profissao, "Profissao");
    }

    public Colonia getColonia() {
        return colonia;
    }

    // A colónia atualiza esta referência quando recebe o habitante.
    void setColonia(Colonia colonia) {
        this.colonia = colonia;
    }

    public String toString() {
        return super.toString() + " - " + getTipo() + ", " + profissao;
    }
}
