package frontend;

import static frontend.Consola.*;

import backend.*;
import java.io.IOException;
import java.time.LocalDate;

// Menu de texto para gerir colónias, utilizadores e missões.
public class Main {

    private static SistemaColonias sistema;

    public static void main(String[] args) {
        try {
            sistema = Ficheiros.carregar();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erro ao abrir colonias.dat. Ficheiro preservado: " + e.getMessage());
            return;
        }
        // Só a primeira execução recebe dados de exemplo.
        if (sistema == null) {
            sistema = new SistemaColonias();
            DadosTeste.carregar(sistema);
            System.out.println("Dados de exemplo carregados.");
        }

        while (true) {
            System.out.println("1 - Entrar   0 - Sair");
            int opcao = lerInt("Opcao: ");
            if (opcao == 0) {
                if (guardar()) break;
                continue;
            }
            if (opcao != 1) continue;

            String email = lerTexto("Email: ");
            Utilizador u = sistema.autenticar(email, lerTexto("Password: "));
            // O perfil vem da conta autenticada.
            if (u == null) {
                System.out.println("Credenciais invalidas");
            } else if (u instanceof Habitante) {
                menuHabitante((Habitante) u);
            } else if (u instanceof GestorColonia) {
                menuMissoes((GestorColonia) u);
            } else if (u instanceof Administrador) {
                menuAdministrador();
            }
            if (u != null) guardar();
        }
        System.out.println("Adeus");
    }

    // Guarda ao terminar a sessão e ao sair do programa.
    static boolean guardar() {
        try {
            Ficheiros.guardar(sistema);
            return true;
        } catch (IOException e) {
            System.out.println("Falha ao guardar. Verifique a pasta e tente novamente: " + e.getMessage());
            return false;
        }
    }

    static void menuHabitante(Habitante h) {
        while (true) {
            System.out.println("===== HABITANTE =====");
            System.out.println("1 - Dados pessoais   2 - Editar dados");
            System.out.println("3 - Minhas missoes   4 - Estatisticas   0 - Terminar sessao");
            switch (lerInt("Opcao: ")) {
                case 1:
                    System.out.println(h);
                    System.out.println("Colonia: " + h.getColonia().getNome());
                    break;
                case 2: editarDados(h); break;
                case 3: verMissoesHabitante(h); break;
                case 4: estatisticasHabitante(h); break;
                case 0: return;
                default: System.out.println("Opcao invalida");
            }
        }
    }

    static void editarDados(Habitante h) {
        System.out.println("1 - Nome   2 - Email   3 - Password   4 - Profissao   0 - Voltar");
        try {
            switch (lerInt("Campo: ")) {
                case 1: h.setNome(lerTexto("Nome: ")); break;
                case 2: sistema.alterarEmail(h, lerTexto("Email: ")); break;
                case 3: h.setPassword(lerTexto("Password: ")); break;
                case 4: h.setProfissao(lerTexto("Profissao: ")); break;
                case 0: return;
                default: System.out.println("Opcao invalida"); return;
            }
            System.out.println("Dados atualizados");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    static void criarGestor() {
        String nome = lerTexto("Nome: ");
        String email = lerTexto("Email: ");
        GestorColonia gestor = new GestorColonia(nome, email, lerTexto("Password: "));
        sistema.registarUtilizador(gestor, null);
        System.out.println("Gestor criado: " + gestor);
    }

    static void menuAdministrador() {
        while (true) {
            System.out.println("===== ADMINISTRADOR =====");
            System.out.println("1 - Listar colonias   2 - Listar utilizadores");
            System.out.println("3 - Criar colonia     4 - Criar habitante");
            System.out.println("5 - Transferir habitante   6 - Ver habitantes");
            System.out.println("7 - Consultar missoes   8 - Estatisticas");
            System.out.println("9 - Criar gestor   10 - Remover habitante ou gestor");
            System.out.println("11 - Editar colonia");
            System.out.println("0 - Terminar sessao");
            try {
                switch (lerInt("Opcao: ")) {
                    case 1: listarColonias(); break;
                    case 2: listarUtilizadores(); break;
                    case 3: criarColonia(); break;
                    case 4: criarHabitante(); break;
                    case 5: transferirHabitante(); break;
                    case 6: verHabitantes(); break;
                    case 7: listarMissoes(null); break;
                    case 8: mostrarEstatisticas(); break;
                    case 9: criarGestor(); break;
                    case 10:
                        listarUtilizadores();
                        sistema.removerUtilizador(lerInt("ID a remover: "));
                        System.out.println("Utilizador removido");
                        break;
                    case 11: editarColonia(); break;
                    case 0: return;
                    default: System.out.println("Opcao invalida");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    static void listarColonias() {
        if (sistema.getColonias().isEmpty()) {
            System.out.println("Nao ha colonias");
            return;
        }
        for (Colonia c : sistema.getColonias()) {
            System.out.println(c + " | Missoes concluidas: " + sistema.missoesConcluidas(c));
        }
    }

    static void listarUtilizadores() {
        for (Utilizador u : sistema.getUtilizadores()) {
            System.out.println(u.getTipo() + " | " + u);
        }
    }

    static void estatisticasHabitante(Habitante h) {
        System.out.println(h.getNome() + " | Missoes realizadas: " + sistema.missoesRealizadas(h)
                + " | Descobertas: " + sistema.descobertasRegistadas(h));
    }

    // A listagem das colónias já inclui as missões concluídas em cada uma.
    static void mostrarEstatisticas() {
        listarColonias();
        for (Utilizador u : sistema.getUtilizadores()) {
            if (u instanceof Habitante) {
                estatisticasHabitante((Habitante) u);
            } else if (u instanceof GestorColonia) {
                System.out.println(u.getNome() + " | Missoes supervisionadas: "
                        + sistema.missoesSupervisionadas((GestorColonia) u));
            }
        }
    }

    static void editarColonia() {
        Colonia c = escolherColonia();
        if (c == null) return;
        String nome = lerTexto("Nome: ");
        String planeta = lerTexto("Planeta: ");
        sistema.alterarColonia(c, nome, planeta);
        System.out.println("Colonia atualizada: " + c);
    }

    static void criarColonia() {
        String nome = lerTexto("Nome: ");
        String planeta = lerTexto("Planeta: ");
        // A validação é a mesma para o menu e para os dados de teste.
        try {
            Colonia c = sistema.criarColonia(nome, planeta);
            System.out.println("Criada: " + c);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // Escolhe a residência antes de pedir os dados pessoais.
    static void criarHabitante() {
        if (sistema.getColonias().isEmpty()) {
            System.out.println("Crie uma colonia primeiro");
            return;
        }
        Colonia colonia = escolherColonia();
        if (colonia == null) return;
        System.out.println("1 - Cientista  2 - Engenheiro  3 - Explorador");
        int tipo = lerInt("Tipo: ");
        if (tipo < 1 || tipo > 3) {
            System.out.println("Tipo invalido");
            return;
        }
        String nome = lerTexto("Nome: ");
        String email = lerTexto("Email: ");
        if (sistema.emailExiste(email)) {
            System.out.println("Email ja registado");
            return;
        }
        String pass = lerTexto("Password: ");
        String prof = lerTexto("Profissao: ");

        Habitante h;
        if (tipo == 1) {
            h = new Cientista(nome, email, pass, prof, lerTexto("Area cientifica: "));
        } else if (tipo == 2) {
            h = new Engenheiro(nome, email, pass, prof, lerTexto("Especialidade: "));
        } else {
            h = new Explorador(nome, email, pass, prof);
        }
        sistema.registarUtilizador(h, colonia);
        System.out.println("Criado: " + h);
    }

    static void transferirHabitante() {
        Colonia c = escolherColonia();
        if (c == null) return;
        Habitante h = escolherHabitante();
        if (h == null) return;

        if (sistema.transferir(h, c)) {
            System.out.println(h.getNome() + " transferido para " + c.getNome());
        } else {
            System.out.println("Habitante ja registado nesta colonia");
        }
    }

    static void verHabitantes() {
        Colonia c = escolherColonia();
        if (c == null) return;
        if (c.getHabitantes().isEmpty()) {
            System.out.println("Sem habitantes");
        }
        for (Habitante h : c.getHabitantes()) {
            System.out.println(h);
        }
    }

    static void menuMissoes(GestorColonia gestor) {
        int op;
        do {
            System.out.println("\n===== MISSOES =====");
            System.out.println("1 - Criar missao");
            System.out.println("2 - Listar missoes");
            System.out.println("3 - Adicionar participante");
            System.out.println("4 - Remover participante");
            System.out.println("5 - Iniciar missao");
            System.out.println("6 - Concluir missao");
            System.out.println("7 - Total de missoes supervisionadas");
            System.out.println("8 - Registar descoberta");
            System.out.println("9 - Consultar descobertas");
            System.out.println("0 - Voltar");
            op = lerInt("Opcao: ");

            switch (op) {
                case 1: criarMissao(gestor); break;
                case 2: listarMissoes(gestor); break;
                case 3: alterarEquipa(gestor, true); break;
                case 4: alterarEquipa(gestor, false); break;
                case 5: iniciarMissao(gestor); break;
                case 6: concluirMissao(gestor); break;
                case 7: System.out.println("Total: " + sistema.missoesSupervisionadas(gestor)); break;
                case 8: registarDescoberta(gestor); break;
                case 9: listarDescobertas(gestor); break;
                case 0: break;
                default: System.out.println("Opcao invalida");
            }
        } while (op != 0);
    }

    static void criarMissao(GestorColonia gestor) {
        // A missão pertence à colónia escolhida, mesmo que a equipa mude.
        Colonia colonia = escolherColonia();
        if (colonia == null) return;

        String designacao = lerTexto("Designacao: ");
        String objetivo = lerTexto("Objetivo: ");
        Missao m = sistema.criarMissao(designacao, objetivo, gestor, colonia);
        System.out.println("Criada: " + m);
    }

    // A consulta do administrador não tem filtro de gestor.
    static boolean listarMissoes(GestorColonia gestor) {
        boolean encontrou = false;
        for (Missao m : sistema.getMissoes()) {
            if (gestor != null && m.getGestor() != gestor) continue;
            encontrou = true;
            System.out.println(m);
            System.out.println("Objetivo: " + m.getObjetivo());
            for (Habitante h : m.getEquipa()) {
                System.out.println("  " + h);
            }
        }
        if (!encontrou) System.out.println("Nao ha missoes");
        return encontrou;
    }

    static Missao escolherMissao(GestorColonia gestor) {
        if (!listarMissoes(gestor)) return null;
        int id = lerInt("ID da missao: ");
        Missao resultado = sistema.procurarMissao(id, gestor);
        if (resultado == null) System.out.println("Missao nao encontrada");
        return resultado;
    }

    // A escolha da missão e do habitante é comum à entrada e à saída da equipa.
    static void alterarEquipa(GestorColonia gestor, boolean adicionar) {
        Missao m = escolherMissao(gestor);
        if (m == null) return;
        if (m.getEstado() == EstadoMissao.CONCLUIDA) {
            System.out.println("A missao ja foi concluida");
            return;
        }
        Habitante h = escolherHabitante();
        if (h == null) return;
        if (adicionar) {
            System.out.println(m.adicionarParticipante(h) ? "Adicionado" : "Ja participa na missao");
        } else {
            System.out.println(m.removerParticipante(h) ? "Removido" : "Nao participa ou tem descobertas registadas");
        }
    }

    static void registarDescoberta(GestorColonia gestor) {
        Missao m = escolherMissao(gestor);
        if (m == null) return;
        if (m.getEstado() == EstadoMissao.PLANEADA || m.getEquipa().isEmpty()) {
            System.out.println("A missao deve ter sido iniciada e ter participantes");
            return;
        }

        // Só se pode escolher um responsável entre os participantes desta missão.
        for (Habitante h : m.getEquipa()) {
            System.out.println(h);
        }
        int id = lerInt("ID do responsavel: ");
        for (Habitante h : m.getEquipa()) {
            if (h.getId() == id) {
                String tipo = lerTexto("Tipo: ");
                LocalDate data = lerData("Data (AAAA-MM-DD): ");
                String descricao = lerTexto("Descricao: ");
                try {
                    Descoberta d = m.registarDescoberta(h, tipo, data, descricao);
                    System.out.println("Registada: " + d);
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
                return;
            }
        }
        System.out.println("O habitante nao pertence a esta equipa");
    }

    static void listarDescobertas(GestorColonia gestor) {
        Missao m = escolherMissao(gestor);
        if (m == null) return;
        if (m.getDescobertas().isEmpty()) {
            System.out.println("Sem descobertas nesta missao");
        }
        for (Descoberta d : m.getDescobertas()) {
            System.out.println(d);
        }
    }

    static void iniciarMissao(GestorColonia gestor) {
        Missao m = escolherMissao(gestor);
        if (m == null) return;
        System.out.println(m.iniciar() ? "Missao iniciada" : "So pode iniciar uma missao planeada");
    }

    static void concluirMissao(GestorColonia gestor) {
        Missao m = escolherMissao(gestor);
        if (m == null) return;
        System.out.println(m.concluir() ? "Missao concluida" : "So pode concluir uma missao em curso");
    }

    static void verMissoesHabitante(Habitante h) {
        // Uma pessoa pode participar em várias missões.
        boolean encontrou = false;
        for (Missao m : sistema.getMissoes()) {
            if (m.participa(h)) {
                System.out.println(m);
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nao participa em nenhuma missao");
        }
    }

    static Colonia escolherColonia() {
        listarColonias();
        int id = lerInt("ID da colonia: ");
        Colonia resultado = sistema.procurarColonia(id);
        if (resultado == null) System.out.println("Colonia nao encontrada");
        return resultado;
    }

    static Habitante escolherHabitante() {
        for (Utilizador u : sistema.getUtilizadores()) {
            if (u instanceof Habitante) {
                System.out.println(u);
            }
        }
        int id = lerInt("ID do habitante: ");
        Habitante resultado = sistema.procurarHabitante(id);
        if (resultado == null) System.out.println("Habitante nao encontrado");
        return resultado;
    }
}
