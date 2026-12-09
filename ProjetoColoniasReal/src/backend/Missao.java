package backend;

import java.util.ArrayList;

public class Missao {

    private static int proximoId = 1;

    private int id;
    private String designacao;
    private String objetivo;
    private ArrayList<Habitante> equipa;
    private GestorColonia gestor;
    private String estado; // FALTA: trocar por enum EstadoMissao

    public Missao(String designacao, String objetivo, GestorColonia gestor) {
        this.id = proximoId++;
        this.designacao = designacao;
        this.objetivo = objetivo;
        this.gestor = gestor;
        this.equipa = new ArrayList<>();
        this.estado = "Planeada";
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

    public GestorColonia getGestor() {
        return gestor;
    }

    public ArrayList<Habitante> getEquipa() {
        return equipa;
    }

    public String getEstado() {
        return estado;
    }

    public void adicionarParticipante(Habitante h) {
        equipa.add(h);
    }

    public enum EstadoMissao{
        PLANEADA,
        EM_CURSO,
        CONCLUIDA
    }


    /*
     * O QUE FALTA NESTA CLASSE:
     *
     * - Criar o enum EstadoMissao (PLANEADA, EM_CURSO, CONCLUIDA) num ficheiro
     *   proprio e usar aqui em vez da String estado (PARCIAL CONCLUIDO - FALTA SUBSTITUIR DURANTE O CODIGO estado POR estadMissao Estado)
     *
     * - removerParticipante(Habitante h)
     *
     * - adicionarParticipante: nao deixar meter o mesmo habitante duas vezes
     *   e nao deixar mexer na equipa se a missao ja estiver concluida
     *
     * - Metodos para mudar o estado: iniciar() e concluir()
     *   (so pode ir de planeada -> em curso -> concluida, nao pode voltar atras)
     *
     * - Validar no construtor: designacao e objetivo nao podem ser vazios,
     *   gestor nao pode ser null
     *
     * - Setters para designacao e objetivo (o gestor tem de poder editar a missao)
     *
     * - toString() para mostrar a missao no menu
     *
     * - Saber se um habitante participa: participa(Habitante h)
     *   (vai ser preciso para "ver as missoes em que participa" e estatisticas)
     *
     * - Pensar: a missao pertence a uma colonia? Se sim, falta o atributo
     *   Colonia aqui (a Colonia tem de contar as missoes concluidas)
     */
}
