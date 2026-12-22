package backend;

public abstract class Utilizador {

    private static int proximoId = 1;

    protected int id;
    protected String nome;
    protected String email;
    protected String password;

    public Utilizador(String nome, String email, String password) {
        this.id = proximoId++;
        this.nome = nome;
        this.email = email;
        this.password = password;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public abstract String getTipo();

    public String toString() {
        return id + " - " + nome + " (" + email + ")";
    }
}
