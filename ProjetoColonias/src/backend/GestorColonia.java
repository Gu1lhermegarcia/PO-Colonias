package backend;

public final class GestorColonia extends MembroColonia {
    GestorColonia(int id, String nome, String email, Credencial credencial, int idColonia) {
        super(id, nome, email, credencial, idColonia);
    }

    @Override
    public String getFuncao() {
        return "Gestor de colónia";
    }
}
