package backend;

public abstract class MembroColonia extends Utilizador {
    private final int idColonia;

    MembroColonia(int id, String nome, String email, Credencial credencial, int idColonia) {
        super(id, nome, email, credencial);
        this.idColonia = idColonia;
    }

    public final int getIdColonia() {
        return idColonia;
    }
}
