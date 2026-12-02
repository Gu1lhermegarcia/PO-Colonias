package backend;

import java.util.ArrayList;

public class Colonia {

    private static int proximoId = 1;

    private int id;
    private String nome;
    private String planeta;
    private ArrayList<Habitante> habitantes;

    public Colonia(String nome, String planeta) {
        this.id = proximoId++;
        this.nome = nome;
        this.planeta = planeta;
        this.habitantes = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getPlaneta() {
        return planeta;
    }

    public ArrayList<Habitante> getHabitantes() {
        return habitantes;
    }

    public void adicionarHabitante(Habitante h) {
        habitantes.add(h);
        h.setColonia(this);
    }

    public void removerHabitante(Habitante h) {
        habitantes.remove(h);
        h.setColonia(null);
    }

    public String toString() {
        return id + " - " + nome + " (" + planeta + "), " + habitantes.size() + " habitantes";
    }
}
