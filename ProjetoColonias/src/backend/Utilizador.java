package backend;

public abstract class Utilizador {
    private final int id;
    private final String nome;
    private final String email;
    private final Credencial credencial;

    Utilizador(int id, String nome, String email, Credencial credencial) {
        this.id = id;
        this.nome = Validacao.texto(nome, "nome completo");
        this.email = Validacao.email(email);
        this.credencial = credencial;
    }

    public final int getId() {
        return id;
    }

    public final String getNome() {
        return nome;
    }

    public final String getEmail() {
        return email;
    }

    final Credencial credencial() {
        return credencial;
    }

    public abstract String getFuncao();
}
