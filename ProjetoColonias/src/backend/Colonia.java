package backend;

import java.io.Serializable;
import java.util.ArrayList;

// Cada colónia mantém a lista dos seus habitantes.
public class Colonia implements Serializable, Identificavel {
    private static final long serialVersionUID = 1L;

    private static int proximoId = 1;

    static int getProximoId() {
        return proximoId;
    }

    static void reporProximoId(int valor) {
        proximoId = valor;
    }

    private int id;
    private String nome;
    private String planeta;
    private ArrayList<Habitante> habitantes;

    public Colonia(String nome, String planeta) {
        alterarDados(nome, planeta);
        this.id = proximoId++;
        this.habitantes = new ArrayList<>();
    }

    final void alterarDados(String nome, String planeta) {
        if (nome == null || nome.trim().isEmpty() || planeta == null || planeta.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome e planeta obrigatorios");
        }
        this.nome = nome.trim();
        this.planeta = planeta.trim();
    }

    @Override
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getPlaneta() {
        return planeta;
    }

    // Devolve uma cópia para impedir alterações diretas à lista.
    public ArrayList<Habitante> getHabitantes() {
        return new ArrayList<>(habitantes);
    }

    public boolean adicionarHabitante(Habitante h) {
        if (h == null || habitantes.contains(h)) {
            return false;
        }

        // Dois registos diferentes podem ter o mesmo email.
        for (Habitante atual : habitantes) {
            if (atual.getEmail().equalsIgnoreCase(h.getEmail())) {
                return false;
            }
        }

        // Só retira o habitante da colónia anterior depois de validar a entrada.
        Colonia anterior = h.getColonia();
        if (anterior != null) {
            anterior.habitantes.remove(h);
        }

        habitantes.add(h);
        h.setColonia(this);
        return true;
    }

    // Só se desliga da colónia quem for removido do sistema.
    void retirarHabitante(Habitante h) {
        if (habitantes.remove(h)) h.setColonia(null);
    }

    public String toString() {
        return id + " - " + nome + " (" + planeta + "), " + habitantes.size() + " habitantes";
    }
}
