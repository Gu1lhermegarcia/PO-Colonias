package backend;

import java.util.ArrayList;

public class Missao {

    private static int proximoId = 1;

    private int id;
    private String designacao;
    private String objetivo;
    private ArrayList<Habitante> equipa;
    private GestorColonia gestor;
    private EstadoMissao estado;

    public Missao(String designacao, String objetivo, GestorColonia gestor) {
        if (gestor == null) {
            throw new IllegalArgumentException("Falta o gestor");
        }
        setDesignacao(designacao);
        setObjetivo(objetivo);
        this.id = proximoId++;
        this.gestor = gestor;
        this.equipa = new ArrayList<>();
        this.estado = EstadoMissao.PLANEADA;
    }

    public int getId() {
        return id;
    }

    public String getDesignacao() {
        return designacao;
    }

    public void setDesignacao(String designacao) {
        if (designacao == null || designacao.trim().isEmpty()) {
            throw new IllegalArgumentException("Designacao invalida");
        }
        this.designacao = designacao.trim();
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        if (objetivo == null || objetivo.trim().isEmpty()) {
            throw new IllegalArgumentException("Objetivo invalido");
        }
        this.objetivo = objetivo.trim();
    }

    public GestorColonia getGestor() {
        return gestor;
    }

    public ArrayList<Habitante> getEquipa() {
        return new ArrayList<>(equipa);
    }

    public EstadoMissao getEstado() {
        return estado;
    }

    public boolean participa(Habitante h) {
        return equipa.contains(h);
    }

    public boolean adicionarParticipante(Habitante h) {
        if (estado == EstadoMissao.CONCLUIDA || h == null || participa(h)) {
            return false;
        }
        return equipa.add(h);
    }

    public boolean removerParticipante(Habitante h) {
        if (estado == EstadoMissao.CONCLUIDA) {
            return false;
        }
        return equipa.remove(h);
    }

    public boolean iniciar() {
        if (estado != EstadoMissao.PLANEADA) {
            return false;
        }
        estado = EstadoMissao.EM_CURSO;
        return true;
    }

    public boolean concluir() {
        if (estado != EstadoMissao.EM_CURSO) {
            return false;
        }
        estado = EstadoMissao.CONCLUIDA;
        return true;
    }

    public String toString() {
        return id + " - " + designacao + " | " + estado + " | Gestor: " + gestor.getNome()
                + " | Participantes: " + equipa.size();
    }
}
