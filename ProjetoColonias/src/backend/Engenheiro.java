package backend;

// A especialidade técnica é definida ao criar o engenheiro.
public class Engenheiro extends Habitante {
    private static final long serialVersionUID = 1L;

    private String especialidade;

    public Engenheiro(String nome, String email, String password, String profissao, String especialidade) {
        super(nome, email, password, profissao);
        this.especialidade = textoObrigatorio(especialidade, "Campo de especializacao");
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
