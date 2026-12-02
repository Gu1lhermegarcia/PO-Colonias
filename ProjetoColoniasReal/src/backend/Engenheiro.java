package backend;

public class Engenheiro extends Habitante {

    private String especialidade;

    public Engenheiro(String nome, String email, String password, String profissao, String especialidade) throws DadosInvalidosException {
        super(nome, email, password, profissao);
        this.especialidade = especialidade;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    @Override
    public String getTipo() {
        return "Engenheiro";
    }

    @Override
    public String toString() {
        // TODO: incluir a especialidade técnica
        return super.toString();
    }
}
