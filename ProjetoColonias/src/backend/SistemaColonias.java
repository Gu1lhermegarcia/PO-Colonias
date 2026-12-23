package backend;

import java.io.Serializable;
import java.util.ArrayList;

// Ponto de registo comum aos menus e aos dados de teste.
public class SistemaColonias implements Serializable {
    private static final long serialVersionUID = 1L;
    private final ArrayList<Colonia> colonias = new ArrayList<>();
    private final ArrayList<Utilizador> utilizadores = new ArrayList<>();
    private final ArrayList<Missao> missoes = new ArrayList<>();

    public boolean estaVazio() {
        return colonias.isEmpty() && utilizadores.isEmpty() && missoes.isEmpty();
    }

    // Os menus podem consultar as listas sem alterar os registos.
    public ArrayList<Colonia> getColonias() {
        return new ArrayList<>(colonias);
    }

    public ArrayList<Utilizador> getUtilizadores() {
        return new ArrayList<>(utilizadores);
    }

    public ArrayList<Missao> getMissoes() {
        return new ArrayList<>(missoes);
    }

    // A pesquisa devolve um objeto do mesmo tipo que os elementos da lista.
    private <T extends Identificavel> T procurar(ArrayList<T> lista, int id) {
        for (T elemento : lista) {
            if (elemento.getId() == id) return elemento;
        }
        return null;
    }

    public Colonia procurarColonia(int id) {
        return procurar(colonias, id);
    }

    public Habitante procurarHabitante(int id) {
        Utilizador u = procurar(utilizadores, id);
        if (u instanceof Habitante) return (Habitante) u;
        return null;
    }

    public Missao procurarMissao(int id, GestorColonia gestor) {
        Missao m = procurar(missoes, id);
        if (m != null && m.getGestor() == gestor) return m;
        return null;
    }

    private void verificarColonia(String nome, String planeta, Colonia atual) {
        // O mesmo nome pode existir em planetas diferentes.
        for (Colonia c : colonias) {
            if (c != atual && nome != null && planeta != null
                    && c.getNome().equalsIgnoreCase(nome.trim())
                    && c.getPlaneta().equalsIgnoreCase(planeta.trim())) {
                throw new IllegalArgumentException("Colonia ja existente neste planeta");
            }
        }
    }

    public void alterarColonia(Colonia c, String nome, String planeta) {
        if (!colonias.contains(c)) throw new IllegalArgumentException("Colonia desconhecida");
        verificarColonia(nome, planeta, c);
        c.alterarDados(nome, planeta);
    }

    public Colonia criarColonia(String nome, String planeta) {
        verificarColonia(nome, planeta, null);
        Colonia nova = new Colonia(nome, planeta);
        colonias.add(nova);
        return nova;
    }

    public Utilizador autenticar(String email, String password) {
        for (Utilizador u : utilizadores) {
            if (u.autenticar(email, password)) return u;
        }
        return null;
    }

    public void alterarEmail(Utilizador u, String email) {
        String novo = Utilizador.textoObrigatorio(email, "Email");
        if (!u.getEmail().equalsIgnoreCase(novo) && emailExiste(novo)) {
            throw new IllegalArgumentException("Email ja registado");
        }
        u.setEmail(novo);
    }

    // Conserva as referências nas missões concluídas para manter o histórico.
    public void removerUtilizador(int id) {
        Utilizador alvo = procurar(utilizadores, id);
        if (!(alvo instanceof Habitante) && !(alvo instanceof GestorColonia)) {
            throw new IllegalArgumentException("Indique um habitante ou gestor");
        }
        for (Missao m : missoes) {
            if (m.getEstado() == EstadoMissao.CONCLUIDA) continue;
            if (m.getGestor() == alvo || (alvo instanceof Habitante && m.participa((Habitante) alvo))) {
                throw new IllegalArgumentException("Utilizador associado a uma missao por concluir");
            }
        }
        if (alvo instanceof Habitante) {
            Habitante h = (Habitante) alvo;
            h.getColonia().retirarHabitante(h);
        }
        utilizadores.remove(alvo);
    }

    public boolean emailExiste(String email) {
        for (Utilizador u : utilizadores) {
            if (u.getEmail().equalsIgnoreCase(email.trim())) return true;
        }
        return false;
    }

    public void registarUtilizador(Utilizador u, Colonia colonia) {
        if (u == null || emailExiste(u.getEmail())) {
            throw new IllegalArgumentException("Utilizador invalido ou email ja registado");
        }
        // Apenas os habitantes precisam de uma colónia de residência.
        if (u instanceof Habitante) {
            if (!colonias.contains(colonia) || !colonia.adicionarHabitante((Habitante) u)) {
                throw new IllegalArgumentException("Colonia invalida ou habitante repetido");
            }
        }
        utilizadores.add(u);
    }

    public boolean transferir(Habitante h, Colonia destino) {
        return utilizadores.contains(h) && colonias.contains(destino) && destino.adicionarHabitante(h);
    }

    public Missao criarMissao(String designacao, String objetivo, GestorColonia gestor, Colonia colonia) {
        if (!utilizadores.contains(gestor) || !colonias.contains(colonia)) {
            throw new IllegalArgumentException("Gestor ou colonia sem registo");
        }
        Missao nova = new Missao(designacao, objetivo, gestor, colonia);
        missoes.add(nova);
        return nova;
    }

    // A contagem acompanha as mudanças de estado sem guardar um segundo total.
    public int missoesConcluidas(Colonia colonia) {
        int total = 0;
        for (Missao m : missoes) {
            if (m.getColonia() == colonia && m.getEstado() == EstadoMissao.CONCLUIDA) {
                total++;
            }
        }
        return total;
    }

    // Uma missão só conta como realizada depois de concluída.
    public int missoesRealizadas(Habitante habitante) {
        int total = 0;
        for (Missao m : missoes) {
            if (m.getEstado() == EstadoMissao.CONCLUIDA && m.participa(habitante)) {
                total++;
            }
        }
        return total;
    }

    // Cada descoberta conta apenas para o habitante responsável.
    public int descobertasRegistadas(Habitante habitante) {
        int total = 0;
        for (Missao m : missoes) {
            for (Descoberta d : m.getDescobertas()) {
                if (d.getResponsavel() == habitante) total++;
            }
        }
        return total;
    }

    public int missoesSupervisionadas(GestorColonia gestor) {
        int total = 0;
        for (Missao m : missoes) {
            if (m.getGestor() == gestor) total++;
        }
        return total;
    }
}
