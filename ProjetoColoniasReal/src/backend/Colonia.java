package backend;

import java.io.Serializable;
import java.util.ArrayList;

public class Colonia implements Serializable {

    private static int proximoId = 1;

    private int id;
    private String nome;
    private String planeta;
    private ArrayList<Habitante> habitantes;

    public Colonia(String nome, String planeta) throws DadosInvalidosException {
        // TODO: validar os campos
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

    public void adicionarHabitante(Habitante h) throws DuplicadoException {
        // TODO: adicionar à lista (sem repetir) e fazer h.setColonia(this)
    }

    public void removerHabitante(Habitante h) {
        // TODO
    }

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
        // TODO: iguais se tiverem o mesmo nome e planeta
        return super.equals(obj);
    }
}
