package frontend;

import java.util.ArrayList;
import java.util.Scanner;

import backend.*;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Colonia> colonias = new ArrayList<>();
    static ArrayList<Utilizador> utilizadores = new ArrayList<>();
    static ArrayList<Missao> missoes = new ArrayList<>();

    public static void main(String[] args) {
        dadosTeste();

        int op;
        do {
            System.out.println();
            System.out.println("===== MENU =====");
            System.out.println("1 - Listar colonias");
            System.out.println("2 - Listar utilizadores");
            System.out.println("3 - Criar colonia");
            System.out.println("4 - Criar habitante");
            System.out.println("5 - Adicionar habitante a colonia");
            System.out.println("6 - Remover habitante da colonia");
            System.out.println("7 - Ver habitantes de uma colonia");
            System.out.println("8 - Missoes");
            System.out.println("0 - Sair");
            op = lerInt("Opcao: ");

            switch (op) {
                case 1: listarColonias(); break;
                case 2: listarUtilizadores(); break;
                case 3: criarColonia(); break;
                case 4: criarHabitante(); break;
                case 5: adicionarHabitante(); break;
                case 6: removerHabitante(); break;
                case 7: verHabitantes(); break;
                case 8: menuMissoes(); break;
                case 0: System.out.println("Adeus"); break;
                default: System.out.println("Opcao invalida");
            }
        } while (op != 0);
    }

    // alguns dados para nao comecar vazio
    static void dadosTeste() {
        Colonia c1 = new Colonia("Base Ares", "Marte");
        Colonia c2 = new Colonia("Nova Lisboa", "Europa");
        colonias.add(c1);
        colonias.add(c2);

        Cientista ana = new Cientista("Ana Silva", "ana@colonia.pt", "123", "Biologa", "Astrobiologia");
        Engenheiro rui = new Engenheiro("Rui Costa", "rui@colonia.pt", "123", "Engenheiro", "Mecanica");
        Explorador joao = new Explorador("Joao Dias", "joao@colonia.pt", "123", "Piloto");
        utilizadores.add(ana);
        utilizadores.add(rui);
        utilizadores.add(joao);
        utilizadores.add(new GestorColonia("Marta Lopes", "marta@colonia.pt", "123"));
        utilizadores.add(new Administrador("Admin", "admin@colonia.pt", "admin"));

        c1.adicionarHabitante(ana);
        c1.adicionarHabitante(rui);
        c2.adicionarHabitante(joao);
    }

    static void listarColonias() {
        if (colonias.isEmpty()) {
            System.out.println("Nao ha colonias");
            return;
        }
        for (Colonia c : colonias) {
            System.out.println(c);
        }
    }

    static void listarUtilizadores() {
        for (Utilizador u : utilizadores) {
            System.out.println(u.getTipo() + " | " + u);
        }
    }

    static void criarColonia() {
        String nome = lerTexto("Nome: ");
        String planeta = lerTexto("Planeta: ");
        Colonia c = new Colonia(nome, planeta);
        colonias.add(c);
        System.out.println("Criada: " + c);
    }

    static void criarHabitante() {
        System.out.println("1 - Cientista  2 - Engenheiro  3 - Explorador");
        int tipo = lerInt("Tipo: ");
        if (tipo < 1 || tipo > 3) {
            System.out.println("Tipo invalido");
            return;
        }
        String nome = lerTexto("Nome: ");
        String email = lerTexto("Email: ");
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
        utilizadores.add(h);
        System.out.println("Criado: " + h);
    }

    static void adicionarHabitante() {
        Colonia c = escolherColonia();
        if (c == null) return;
        Habitante h = escolherHabitante();
        if (h == null) return;

        // se ja estava noutra colonia, tira de la primeiro
        if (h.getColonia() != null) {
            h.getColonia().removerHabitante(h);
        }
        c.adicionarHabitante(h);
        System.out.println(h.getNome() + " adicionado a " + c.getNome());
    }

    static void removerHabitante() {
        Colonia c = escolherColonia();
        if (c == null) return;
        if (c.getHabitantes().isEmpty()) {
            System.out.println("Esta colonia nao tem habitantes");
            return;
        }
        for (Habitante h : c.getHabitantes()) {
            System.out.println(h);
        }
        int id = lerInt("ID do habitante: ");
        Habitante escolhido = null;
        for (Habitante h : c.getHabitantes()) {
            if (h.getId() == id) {
                escolhido = h;
            }
        }
        if (escolhido == null) {
            System.out.println("Nao existe nesta colonia");
        } else {
            c.removerHabitante(escolhido);
            System.out.println("Removido");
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

    static void menuMissoes() {
        int op;
        do {
            System.out.println("\n===== MISSOES =====");
            System.out.println("1 - Criar missao");
            System.out.println("2 - Listar missoes");
            System.out.println("3 - Adicionar participante");
            System.out.println("4 - Remover participante");
            System.out.println("5 - Iniciar missao");
            System.out.println("6 - Concluir missao");
            System.out.println("7 - Ver missoes de um habitante");
            System.out.println("0 - Voltar");
            op = lerInt("Opcao: ");

            switch (op) {
                case 1: criarMissao(); break;
                case 2: listarMissoes(); break;
                case 3: alterarEquipa(true); break;
                case 4: alterarEquipa(false); break;
                case 5: iniciarMissao(); break;
                case 6: concluirMissao(); break;
                case 7: verMissoesHabitante(); break;
                case 0: break;
                default: System.out.println("Opcao invalida");
            }
        } while (op != 0);
    }

    static void criarMissao() {
        for (Utilizador u : utilizadores) {
            if (u instanceof GestorColonia) {
                System.out.println(u);
            }
        }
        int id = lerInt("ID do gestor: ");
        for (Utilizador u : utilizadores) {
            if (u instanceof GestorColonia && u.getId() == id) {
                String designacao = lerTexto("Designacao: ");
                String objetivo = lerTexto("Objetivo: ");
                try {
                    Missao m = new Missao(designacao, objetivo, (GestorColonia) u);
                    missoes.add(m);
                    System.out.println("Criada: " + m);
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
                return;
            }
        }
        System.out.println("Gestor nao encontrado");
    }

    static void listarMissoes() {
        if (missoes.isEmpty()) {
            System.out.println("Nao ha missoes");
        }
        for (Missao m : missoes) {
            System.out.println(m);
            System.out.println("Objetivo: " + m.getObjetivo());
            for (Habitante h : m.getEquipa()) {
                System.out.println("  " + h);
            }
        }
    }

    static Missao escolherMissao() {
        listarMissoes();
        if (missoes.isEmpty()) return null;
        int id = lerInt("ID da missao: ");
        for (Missao m : missoes) {
            if (m.getId() == id) {
                return m;
            }
        }
        System.out.println("Missao nao encontrada");
        return null;
    }

    static void alterarEquipa(boolean adicionar) {
        Missao m = escolherMissao();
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
            System.out.println(m.removerParticipante(h) ? "Removido" : "Nao participa na missao");
        }
    }

    static void iniciarMissao() {
        Missao m = escolherMissao();
        if (m == null) return;
        System.out.println(m.iniciar() ? "Missao iniciada" : "So pode iniciar uma missao planeada");
    }

    static void concluirMissao() {
        Missao m = escolherMissao();
        if (m == null) return;
        System.out.println(m.concluir() ? "Missao concluida" : "So pode concluir uma missao em curso");
    }

    static void verMissoesHabitante() {
        Habitante h = escolherHabitante();
        if (h == null) return;
        boolean encontrou = false;
        for (Missao m : missoes) {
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
        for (Colonia c : colonias) {
            if (c.getId() == id) {
                return c;
            }
        }
        System.out.println("Colonia nao encontrada");
        return null;
    }

    static Habitante escolherHabitante() {
        for (Utilizador u : utilizadores) {
            if (u instanceof Habitante) {
                System.out.println(u);
            }
        }
        int id = lerInt("ID do habitante: ");
        for (Utilizador u : utilizadores) {
            if (u instanceof Habitante && u.getId() == id) {
                return (Habitante) u;
            }
        }
        System.out.println("Habitante nao encontrado");
        return null;
    }

    static int lerInt(String msg) {
        while (true) {
            System.out.print(msg);
            String linha = sc.nextLine();
            try {
                return Integer.parseInt(linha.trim());
            } catch (NumberFormatException e) {
                System.out.println("Tem de ser um numero");
            }
        }
    }

    static String lerTexto(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }
}
