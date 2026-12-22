package backend;

public class Cientista extends Habitante {

    private String areaCientifica;

    public Cientista(String nome, String email, String password, String profissao, String areaCientifica) {
        super(nome, email, password, profissao);
        this.areaCientifica = areaCientifica;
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
