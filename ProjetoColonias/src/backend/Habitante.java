package backend;

public final class Habitante extends MembroColonia {
    private final Profissao profissao;
    private final String especializacao;

    Habitante(int id, String nome, String email, Credencial credencial, int idColonia,
              Profissao profissao, String especializacao) {
        super(id, nome, email, credencial, idColonia);
        if (profissao == null) {
            throw new IllegalArgumentException("Selecione uma profissão.");
        }
        this.profissao = profissao;
        String campo = profissao.getCampoEspecializacao();
        if (campo != null) {
            this.especializacao = Validacao.texto(especializacao, campo);
        } else {
            if (especializacao != null && !especializacao.isBlank()) {
                throw new IllegalArgumentException("O explorador não tem especialização.");
            }
            this.especializacao = "";
        }
    }

    public Profissao getProfissao() {
        return profissao;
    }

    public String getEspecializacao() {
        return especializacao;
    }

    Habitante comDadosPessoais(String nome, String email) {
        return new Habitante(getId(), nome, email, credencial(), getIdColonia(), profissao, especializacao);
    }

    @Override
    public String getFuncao() {
        return profissao.toString();
    }
}
