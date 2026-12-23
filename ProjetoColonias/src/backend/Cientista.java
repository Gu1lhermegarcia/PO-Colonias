package backend;

// Além da profissão, o cientista indica a sua área de investigação.
public class Cientista extends Habitante {
    private static final long serialVersionUID = 1L;

    private String areaCientifica;

    public Cientista(String nome, String email, String password, String profissao, String areaCientifica) {
        super(nome, email, password, profissao);
        this.areaCientifica = textoObrigatorio(areaCientifica, "Campo de especializacao");
    }

    public String getAreaCientifica() {
        return areaCientifica;
    }

    public String getTipo() {
        return "Cientista";
    }

    public String toString() {
        return super.toString() + " - Área: " + areaCientifica;
    }
}
