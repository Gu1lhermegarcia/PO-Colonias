package backend;

import java.io.Serializable;

// Os três perfis partilham a mesma sequência de identificadores.
public abstract class Utilizador implements Serializable, Identificavel {
    private static final long serialVersionUID = 1L;

    private static int proximoId = 1;

    static int getProximoId() {
        return proximoId;
    }

    static void reporProximoId(int valor) {
        proximoId = valor;
    }


    protected int id;
    protected String nome;
    protected String email;
    protected String password;

    public Utilizador(String nome, String email, String password) {
        setNome(nome);
        setEmail(email);
        setPassword(password);
        this.id = proximoId++;
    }

    @Override
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    // Rejeita campos vazios, mesmo quando contêm apenas espaços.
    protected static String textoObrigatorio(String texto, String campo) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " obrigatorio");
        }
        return texto.trim();
    }

    public final void setNome(String nome) {
        this.nome = textoObrigatorio(nome, "Nome");
    }

    public final void setEmail(String email) {
        String valor = textoObrigatorio(email, "Email");
        if (!valor.matches("[^@\\s]+@[^@\\s.]+(\\.[^@\\s.]+)+")) {
            throw new IllegalArgumentException("Email invalido");
        }
        this.email = valor;
    }

    public final void setPassword(String password) {
        textoObrigatorio(password, "Password");
        this.password = password;
    }

    public boolean autenticar(String email, String password) {
        return this.email.equalsIgnoreCase(email) && this.password.equals(password);
    }

    public abstract String getTipo();

    public String toString() {
        return id + " - " + nome + " (" + email + ")";
    }
}
