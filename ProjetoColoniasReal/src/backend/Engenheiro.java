package backend;

public class Engenheiro extends Habitante {

    private String especialidade;

    public Engenheiro(String nome, String email, String password, String profissao, String especialidade) {
        super(nome, email, password, profissao);
        this.especialidade = especialidade;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public String getTipo() {
        return "Engenheiro";
    }

    public String toString() {
        return super.toString() + " - Especialidade: " + especialidade;
    }
}
