package backend;

/**
 * Habitante de uma colónia. É abstrata: um habitante é sempre
 * Cientista, Engenheiro ou Explorador.
 */
public abstract class Habitante extends Utilizador {

    private String profissao;
    private Colonia colonia; // definida quando o habitante é adicionado a uma colónia

    public Habitante(String nome, String email, String password, String profissao) throws DadosInvalidosException {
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

    // As estatísticas (missões e descobertas) são calculadas no SistemaColonias.
}
