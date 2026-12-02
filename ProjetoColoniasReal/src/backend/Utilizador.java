package backend;

import java.io.Serializable;

/**
 * Superclasse de todos os utilizadores que fazem login no sistema:
 * habitantes, gestores de colónia e administradores.
 */
public abstract class Utilizador implements Serializable {

    private static int proximoId = 1;

    protected int id;
    protected String nome;
    protected String email;
    protected String password;

    public Utilizador(String nome, String email, String password) throws DadosInvalidosException {
        // TODO: validar que nenhum campo está vazio e que o email tem @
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

    public void setNome(String nome) throws DadosInvalidosException {
        // TODO: validar antes de alterar
        this.nome = nome;
    }

    public void setEmail(String email) throws DadosInvalidosException {
        // TODO: validar antes de alterar
        this.email = email;
    }

    public void setPassword(String password) throws DadosInvalidosException {
        // TODO: validar antes de alterar
        this.password = password;
    }

    public boolean autenticar(String email, String password) {
        // TODO: devolver true se o email e a password coincidirem
        return false;
    }

    /** Cada subclasse diz o seu tipo: "Cientista", "Gestor", etc. */
    public abstract String getTipo();

    /** Usar depois de carregar o ficheiro, para não repetir ids. */
    public static void atualizarProximoId(int maiorIdExistente) {
        // TODO
    }

    @Override
    public String toString() {
        // TODO
        return super.toString();
    }

    @Override
    public boolean equals(Object obj) {
        // TODO: dois utilizadores são iguais se tiverem o mesmo email
        return super.equals(obj);
    }
}
