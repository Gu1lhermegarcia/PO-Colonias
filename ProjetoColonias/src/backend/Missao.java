package backend;

import java.io.Serializable;
import java.util.ArrayList;
import java.time.LocalDate;

// A missão controla as mudanças de estado e a composição da equipa.
public class Missao implements Serializable, Identificavel {
    private static final long serialVersionUID = 1L;

    private static int proximoId = 1;

    static int getProximoId() {
        return proximoId;
    }

    static void reporProximoId(int valor) {
        proximoId = valor;
    }

    private int id;
    private String designacao;
    private String objetivo;
    private ArrayList<Habitante> equipa;
    private final ArrayList<Descoberta> descobertas = new ArrayList<>();
    private GestorColonia gestor;
    private final Colonia colonia;
    private EstadoMissao estado;

    public Missao(String designacao, String objetivo, GestorColonia gestor, Colonia colonia) {
        if (colonia == null) {
            throw new IllegalArgumentException("Falta a colonia");
        }
        this.colonia = colonia;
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

    @Override
    public int getId() {
        return id;
    }

    public String getDesignacao() {
        return designacao;
    }

    public final void setDesignacao(String designacao) {
        if (designacao == null || designacao.trim().isEmpty()) {
            throw new IllegalArgumentException("Designacao invalida");
        }
        this.designacao = designacao.trim();
    }

    public String getObjetivo() {
        return objetivo;
    }

    public final void setObjetivo(String objetivo) {
        if (objetivo == null || objetivo.trim().isEmpty()) {
            throw new IllegalArgumentException("Objetivo invalido");
        }
        this.objetivo = objetivo.trim();
    }

    public Colonia getColonia() {
        return colonia;
    }

    public GestorColonia getGestor() {
        return gestor;
    }

    // A cópia impede alterações à equipa fora dos métodos da missão.
    public ArrayList<Habitante> getEquipa() {
        return new ArrayList<>(equipa);
    }

    public EstadoMissao getEstado() {
        return estado;
    }

    public boolean participa(Habitante h) {
        return equipa.contains(h);
    }

    // Depois de concluída a missão, a equipa fica fechada.
    public boolean adicionarParticipante(Habitante h) {
        if (estado == EstadoMissao.CONCLUIDA || h == null || participa(h)) {
            return false;
        }
        return equipa.add(h);
    }

    public ArrayList<Descoberta> getDescobertas() {
        return new ArrayList<>(descobertas);
    }

    public Descoberta registarDescoberta(Habitante h, String tipo, LocalDate data, String descricao) {
        if (estado == EstadoMissao.PLANEADA) {
            throw new IllegalArgumentException("A missao ainda nao foi iniciada");
        }
        Descoberta d = new Descoberta(this, h, tipo, data, descricao);
        descobertas.add(d);
        return d;
    }

    public boolean removerParticipante(Habitante h) {
        if (estado == EstadoMissao.CONCLUIDA) {
            return false;
        }
        // Mantém na equipa os responsáveis pelas descobertas já registadas.
        for (Descoberta d : descobertas) {
            if (d.getResponsavel() == h) return false;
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
        return id + " - " + designacao + " | " + estado + " | Colonia: " + colonia.getNome()
                + " | Gestor: " + gestor.getNome()
                + " | Participantes: " + equipa.size();
    }
}
