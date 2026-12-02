package backend;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Classe central: guarda todos os dados do sistema.
 * Gravar o estado do programa é gravar este objeto.
 */
public class SistemaColonias implements Serializable {

    private ArrayList<Utilizador> utilizadores;
    private ArrayList<Colonia> colonias;
    private ArrayList<Missao> missoes;
    private ArrayList<Descoberta> descobertas;

    public SistemaColonias() {
        this.utilizadores = new ArrayList<>();
        this.colonias = new ArrayList<>();
        this.missoes = new ArrayList<>();
        this.descobertas = new ArrayList<>();
    }

    // ---------- Utilizadores ----------

    /** Devolve o utilizador com este email e password, ou null se não existir. */
    public Utilizador autenticar(String email, String password) {
        // TODO
        return null;
    }

    public void adicionarUtilizador(Utilizador u) throws DuplicadoException {
        // TODO: lançar exceção se o email já existir
    }

    public void removerUtilizador(int id) throws DadosInvalidosException {
        // TODO
    }

    public ArrayList<Utilizador> getUtilizadores() {
        return utilizadores;
    }

    // ---------- Colónias, missões e descobertas ----------

    public Colonia criarColonia(String nome, String planeta) throws DadosInvalidosException, DuplicadoException {
        // TODO
        return null;
    }

    public Missao criarMissao(String designacao, String objetivo, Colonia colonia, GestorColonia gestor) throws DadosInvalidosException {
        // TODO
        return null;
    }

    public Descoberta registarDescoberta(Missao missao, Habitante responsavel, String tipo, LocalDate data, String descricao) throws DadosInvalidosException {
        // TODO
        return null;
    }

    public ArrayList<Colonia> getColonias() {
        return colonias;
    }

    public ArrayList<Missao> getMissoes() {
        return missoes;
    }

    public ArrayList<Descoberta> getDescobertas() {
        return descobertas;
    }

    // ---------- Estatísticas (calculadas, não guardadas) ----------

    public ArrayList<Missao> getMissoesDe(Habitante h) {
        // TODO
        return new ArrayList<>();
    }

    public int getNumDescobertasDe(Habitante h) {
        // TODO
        return 0;
    }

    public int getNumMissoesSupervisionadas(GestorColonia g) {
        // TODO
        return 0;
    }

    public int getNumMissoesConcluidas(Colonia c) {
        // TODO
        return 0;
    }

    // ---------- Persistência ----------

    public static void gravar(SistemaColonias s, String ficheiro) {
        // TODO: ObjectOutputStream
    }

    public static SistemaColonias carregar(String ficheiro) {
        // TODO: ObjectInputStream; depois de carregar, acertar os contadores de ids
        return null;
    }
}
