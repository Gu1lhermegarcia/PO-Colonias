package backend;

public final class Administrador extends Utilizador {
    Administrador(int id, String nome, String email, Credencial credencial) {
        super(id, nome, email, credencial);
    }

    @Override
    public String getFuncao() {
        return "Administrador";
    }
}
