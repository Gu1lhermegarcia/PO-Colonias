package frontend;

import backend.Administrador;
import backend.Colonia;
import backend.GestorColonia;
import backend.Habitante;
import backend.MembroColonia;
import backend.Profissao;
import backend.SistemaColonias;
import backend.Utilizador;
import java.io.EOFException;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public final class Main {
    private final Entrada entrada = new Entrada();
    private final SistemaColonias sistema = new SistemaColonias(Path.of("dados", "colonias.dat"));

    public static void main(String[] args) {
        try {
            new Main().executar();
        } catch (EOFException fim) {
            System.out.println("\nSessão terminada.");
        } catch (IOException erro) {
            System.err.println("Não foi possível aceder aos dados. " + erro.getMessage());
            System.exit(1);
        }
    }

    private void executar() throws IOException {
        System.out.println("Gestão de colónias espaciais");
        while (sistema.precisaDeAdministrador()) {
            try {
                System.out.println("\nPrimeira utilização — crie a conta de administrador.");
                String nome = entrada.texto("Nome completo: ");
                String email = entrada.texto("Email: ");
                char[] passe = entrada.palavraPasse();
                try {
                    sistema.criarAdministradorInicial(nome, email, passe);
                } finally {
                    Arrays.fill(passe, '\0');
                }
                System.out.println("Administrador criado.");
            } catch (IllegalArgumentException | IllegalStateException erro) {
                System.out.println(erro.getMessage());
            }
        }
        while (true) {
            Utilizador atual = sistema.getUtilizadorAtual();
            try {
                if (atual == null) {
                    System.out.println("\n1 - Iniciar sessão\n0 - Sair");
                    switch (entrada.numero("Opção: ")) {
                        case 0 -> { return; }
                        case 1 -> iniciarSessao();
                        default -> opcaoInvalida();
                    }
                } else if (atual instanceof Administrador) {
                    menuAdministrador();
                } else if (atual instanceof Habitante habitante) {
                    menuHabitante(habitante);
                } else if (atual instanceof GestorColonia gestor) {
                    menuGestor(gestor);
                }
            } catch (IllegalArgumentException | IllegalStateException erro) {
                System.out.println(erro.getMessage());
            } catch (EOFException fim) {
                throw fim;
            } catch (IOException erro) {
                System.out.println("Operação interrompida. " + erro.getMessage());
            }
        }
    }

    private void iniciarSessao() throws IOException {
        String email = entrada.texto("Email: ");
        char[] passe = entrada.palavraPasse();
        try {
            Utilizador atual = sistema.autenticar(email, passe);
            System.out.printf("Sessão iniciada por %s (%s).%n", atual.getNome(), atual.getFuncao());
        } finally {
            Arrays.fill(passe, '\0');
        }
    }

    private void menuAdministrador() throws IOException {
        System.out.println("""

                Administrador
                1 - Listar colónias
                2 - Criar colónia
                3 - Editar colónia
                4 - Remover colónia
                5 - Consultar membros de uma colónia
                6 - Adicionar habitante
                7 - Adicionar gestor
                8 - Remover habitante ou gestor
                0 - Terminar sessão""");
        switch (entrada.numero("Opção: ")) {
            case 0 -> sistema.terminarSessao();
            case 1 -> mostrarColonias();
            case 2 -> {
                Colonia colonia = sistema.criarColonia(entrada.texto("Nome da colónia: "), entrada.texto("Planeta: "));
                System.out.println("Colónia criada com o ID " + colonia.id() + ".");
            }
            case 3 -> editarColonia();
            case 4 -> removerColonia();
            case 5 -> mostrarMembros(escolherColonia());
            case 6 -> adicionarMembro(true);
            case 7 -> adicionarMembro(false);
            case 8 -> removerMembro();
            default -> opcaoInvalida();
        }
    }

    private List<Colonia> mostrarColonias() throws IOException {
        List<Colonia> colonias = sistema.listarColonias();
        if (colonias.isEmpty()) {
            System.out.println("Ainda não há colónias.");
        }
        for (Colonia colonia : colonias) {
            System.out.printf("#%d  %s — %s%n", colonia.id(), colonia.nome(), colonia.planeta());
        }
        return colonias;
    }

    private Colonia escolherColonia() throws IOException {
        if (mostrarColonias().isEmpty()) {
            throw new IllegalStateException("Crie primeiro uma colónia.");
        }
        return sistema.consultarColonia(entrada.numero("ID da colónia: "));
    }

    private void editarColonia() throws IOException {
        Colonia colonia = escolherColonia();
        System.out.println("Prima Enter para manter o valor apresentado.");
        String nome = entrada.editar("Nome da colónia", colonia.nome());
        String planeta = entrada.editar("Planeta", colonia.planeta());
        sistema.editarColonia(colonia.id(), nome, planeta);
        System.out.println("Colónia atualizada.");
    }

    private void removerColonia() throws IOException {
        Colonia colonia = escolherColonia();
        if (entrada.confirmaRemocao(colonia.nome())) {
            sistema.removerColonia(colonia.id());
            System.out.println("Colónia removida.");
        }
    }

    private List<MembroColonia> mostrarMembros(Colonia colonia) throws IOException {
        List<MembroColonia> membros = sistema.listarMembros(colonia.id());
        System.out.printf("Membros de %s (%s)%n", colonia.nome(), colonia.planeta());
        if (membros.isEmpty()) {
            System.out.println("Ainda não há membros nesta colónia.");
        }
        for (MembroColonia membro : membros) {
            System.out.printf("#%d  %s — %s — %s%n", membro.getId(), membro.getNome(), membro.getFuncao(), membro.getEmail());
        }
        return membros;
    }

    private Profissao escolherProfissao() throws IOException {
        Profissao[] profissoes = Profissao.values();
        for (int i = 0; i < profissoes.length; i++) {
            System.out.printf("%d - %s%n", i + 1, profissoes[i]);
        }
        int escolha = entrada.numero("Profissão: ");
        if (escolha < 1 || escolha > profissoes.length) {
            throw new IllegalArgumentException("Profissão inválida.");
        }
        return profissoes[escolha - 1];
    }

    private void adicionarMembro(boolean habitante) throws IOException {
        Colonia colonia = escolherColonia();
        String nome = entrada.texto("Nome completo: ");
        String email = entrada.texto(habitante ? "Email institucional: " : "Email: ");
        Profissao profissao = habitante ? escolherProfissao() : null;
        String especializacao = "";
        if (profissao != null && profissao.getCampoEspecializacao() != null) {
            especializacao = entrada.texto(profissao.getCampoEspecializacao() + ": ");
        }
        char[] passe = entrada.palavraPasse();
        try {
            MembroColonia membro = habitante
                    ? sistema.adicionarHabitante(colonia.id(), nome, email, passe, profissao, especializacao)
                    : sistema.adicionarGestor(colonia.id(), nome, email, passe);
            System.out.printf("%s adicionado com o ID %d.%n", membro.getFuncao(), membro.getId());
        } finally {
            Arrays.fill(passe, '\0');
        }
    }

    private void removerMembro() throws IOException {
        List<MembroColonia> membros = mostrarMembros(escolherColonia());
        if (membros.isEmpty()) {
            return;
        }
        int id = entrada.numero("ID do membro a remover: ");
        MembroColonia membro = membros.stream().filter(m -> m.getId() == id).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Esse ID não pertence a um membro desta colónia."));
        if (entrada.confirmaRemocao(membro.getNome())) {
            sistema.removerMembro(id);
            System.out.println("Membro removido.");
        }
    }

    private void menuHabitante(Habitante habitante) throws IOException {
        System.out.println("\nHabitante\n1 - Ver os meus dados\n2 - Editar os meus dados\n0 - Terminar sessão");
        switch (entrada.numero("Opção: ")) {
            case 0 -> sistema.terminarSessao();
            case 1 -> {
                Colonia colonia = sistema.consultarColonia(habitante.getIdColonia());
                System.out.printf("ID: %d%nNome: %s%nEmail: %s%nColónia: %s (%s)%nProfissão: %s%n",
                        habitante.getId(), habitante.getNome(), habitante.getEmail(),
                        colonia.nome(), colonia.planeta(), habitante.getProfissao());
                String campo = habitante.getProfissao().getCampoEspecializacao();
                if (campo != null) {
                    System.out.println(campo + ": " + habitante.getEspecializacao());
                }
            }
            case 2 -> {
                System.out.println("Prima Enter para manter o valor apresentado.");
                String nome = entrada.editar("Nome completo", habitante.getNome());
                String email = entrada.editar("Email institucional", habitante.getEmail());
                sistema.editarDadosPessoais(nome, email);
                System.out.println("Dados pessoais atualizados.");
            }
            default -> opcaoInvalida();
        }
    }

    private void menuGestor(GestorColonia gestor) throws IOException {
        System.out.println("\nGestor de colónia\n1 - Consultar os membros da minha colónia\n0 - Terminar sessão");
        switch (entrada.numero("Opção: ")) {
            case 0 -> sistema.terminarSessao();
            case 1 -> mostrarMembros(sistema.consultarColonia(gestor.getIdColonia()));
            default -> opcaoInvalida();
        }
    }

    private static void opcaoInvalida() {
        throw new IllegalArgumentException("Escolha uma das opções do menu.");
    }
}
