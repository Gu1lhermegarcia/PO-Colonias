package backend;

import java.io.Serializable;
import java.util.ArrayList;

public class Missao implements Serializable {

    private static int proximoId = 1;

    private int id;
    private String designacao;
    private String objetivo;
    private Colonia colonia;
    private GestorColonia gestor;
    private ArrayList<Habitante> equipa;
    private EstadoMissao estado;

    public Missao(String designacao, String objetivo, Colonia colonia, GestorColonia gestor) throws DadosInvalidosException {
        // TODO: validar os campos
        this.id = proximoId++;
        this.designacao = designacao;
        this.objetivo = objetivo;
        this.colonia = colonia;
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

    public String getObjetivo() {
        return objetivo;
    }

    public Colonia getColonia() {
        return colonia;
    }

    public GestorColonia getGestor() {
        return gestor;
    }

    public ArrayList<Habitante> getEquipa() {
        return equipa;
    }

    public EstadoMissao getEstado() {
        return estado;
    }

    public void adicionarParticipante(Habitante h) throws DadosInvalidosException {
        // TODO: lançar exceção se já estiver na equipa ou for de outra colónia
    }

    public void removerParticipante(Habitante h) throws DadosInvalidosException {
        // TODO: lançar exceção se não estiver na equipa
    }

    public boolean temParticipante(Habitante h) {
        // TODO
        return false;
    }

    public void iniciar() throws DadosInvalidosException {
        // TODO: só pode passar de PLANEADA para EM_CURSO
    }

    public void concluir() throws DadosInvalidosException {
        // TODO: só pode passar de EM_CURSO para CONCLUIDA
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
}
