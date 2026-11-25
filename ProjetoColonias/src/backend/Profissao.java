package backend;

public enum Profissao {
    CIENTISTA("Cientista", "Área científica principal"),
    ENGENHEIRO("Engenheiro", "Especialidade técnica"),
    EXPLORADOR("Explorador", null);

    private final String designacao;
    private final String campoEspecializacao;

    Profissao(String designacao, String campoEspecializacao) {
        this.designacao = designacao;
        this.campoEspecializacao = campoEspecializacao;
    }

    public String getCampoEspecializacao() {
        return campoEspecializacao;
    }

    @Override
    public String toString() {
        return designacao;
    }
}
