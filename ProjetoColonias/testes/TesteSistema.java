package testes;

import backend.Administrador;
import backend.Colonia;
import backend.GestorColonia;
import backend.Habitante;
import backend.Profissao;
import backend.SistemaColonias;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class TesteSistema {
    private static final char[] PASSE = "uma passe de teste".toCharArray();

    public static void main(String[] args) throws IOException {
        Path pasta = Files.createTempDirectory("teste-po-");
        Path ficheiro = pasta.resolve("colonias.dat");
        try {
            verificarFluxo(ficheiro);
            System.out.println("Passaram os testes de autenticação, colónias, membros, perfis e persistência.");
        } finally {
            Files.deleteIfExists(ficheiro);
            Files.deleteIfExists(pasta.resolve("colonias.dat.lock"));
            Files.delete(pasta);
        }
    }

    private static void verificarFluxo(Path ficheiro) throws IOException {
        SistemaColonias admin = new SistemaColonias(ficheiro);
        verificar(admin.precisaDeAdministrador(), "Primeira utilização");
        rejeita(() -> admin.criarColonia("Aurora", "Marte"), "Inicie sessão");
        rejeita(() -> admin.criarAdministradorInicial("Rita", "email-inválido", PASSE), "email válido");
        rejeita(() -> admin.criarAdministradorInicial("Rita", "admin@po.pt", new char[0]), "palavra-passe");
        admin.criarAdministradorInicial("Rita Silva", "admin@po.pt", PASSE);
        rejeita(() -> admin.criarAdministradorInicial("Outra", "a@po.pt", PASSE), "já foi criado");
        rejeita(() -> admin.autenticar("admin@po.pt", "errada".toCharArray()), "incorretos");
        verificar(admin.autenticar(" ADMIN@po.pt ", PASSE) instanceof Administrador, "Entrada do administrador");

        Colonia aurora = admin.criarColonia("Aurora", "Marte");
        Colonia horizonte = admin.criarColonia("Horizonte", "Vénus");
        rejeita(() -> admin.criarColonia(" aurora ", "Marte"), "esse nome");
        rejeita(() -> admin.editarColonia(horizonte.id(), "Aurora", "Marte"), "esse nome");
        verificar(admin.consultarColonia(horizonte.id()).equals(horizonte), "Edição recusada preserva a colónia");
        admin.editarColonia(horizonte.id(), "Horizonte Sul", "Vénus");
        verificar(admin.listarColonias().size() == 2, "Listagem de colónias");

        Habitante cientista = admin.adicionarHabitante(aurora.id(), "Ana Luz", "ana@po.pt", PASSE,
                Profissao.CIENTISTA, "Geologia");
        Habitante engenheiro = admin.adicionarHabitante(aurora.id(), "Rui Melo", "rui@po.pt", PASSE,
                Profissao.ENGENHEIRO, "Robótica");
        Habitante explorador = admin.adicionarHabitante(horizonte.id(), "Ivo Dias", "ivo@po.pt", PASSE,
                Profissao.EXPLORADOR, "");
        GestorColonia gestor = admin.adicionarGestor(aurora.id(), "Luísa Costa", "gestor@po.pt", PASSE);
        rejeita(() -> admin.adicionarGestor(aurora.id(), "Outro", " ANA@po.pt ", PASSE), "outro utilizador");
        rejeita(() -> admin.adicionarGestor(999, "Outro", "outro@po.pt", PASSE), "inexistente");
        rejeita(() -> admin.adicionarHabitante(aurora.id(), "A", "a@po.pt", PASSE,
                Profissao.CIENTISTA, " "), "Área científica");
        rejeita(() -> admin.adicionarHabitante(aurora.id(), "A", "a@po.pt", PASSE,
                Profissao.ENGENHEIRO, ""), "Especialidade técnica");
        rejeita(() -> admin.removerColonia(aurora.id()), "ainda tem");
        rejeita(() -> admin.removerMembro(admin.getUtilizadorAtual().getId()), "habitante ou gestor");
        verificar(admin.listarMembros(aurora.id()).size() == 3, "Apenas os membros da colónia escolhida");

        SistemaColonias pessoal = new SistemaColonias(ficheiro);
        verificar(!pessoal.precisaDeAdministrador(), "Reabertura do ficheiro");
        Habitante ana = (Habitante) pessoal.autenticar("ana@po.pt", PASSE);
        verificar(ana.getId() == cientista.getId() && ana.getEspecializacao().equals("Geologia"), "Dados da cientista");
        rejeita(() -> pessoal.listarColonias(), "administrador");
        rejeita(() -> pessoal.consultarColonia(horizonte.id()), "sua colónia");
        rejeita(() -> pessoal.editarDadosPessoais("Outro nome", "GESTOR@po.pt"), "outro utilizador");
        verificar(pessoal.getUtilizadorAtual().getNome().equals("Ana Luz"), "Edição recusada preserva o perfil");
        Habitante editada = pessoal.editarDadosPessoais("Ana Luz Reis", "ana.reis@po.pt");
        verificar(editada.getId() == ana.getId() && editada.getProfissao() == Profissao.CIENTISTA
                && editada.getIdColonia() == aurora.id(), "Edição preserva identidade, profissão e colónia");
        pessoal.terminarSessao();
        rejeita(() -> pessoal.editarDadosPessoais("Outra", "outra@po.pt"), "Inicie sessão");

        SistemaColonias reaberto = new SistemaColonias(ficheiro);
        rejeita(() -> reaberto.autenticar("ana@po.pt", PASSE), "incorretos");
        verificar(reaberto.autenticar("ana.reis@po.pt", PASSE).getNome().equals("Ana Luz Reis"), "Novo email após reinício");
        verificar(reaberto.autenticar("gestor@po.pt", PASSE) instanceof GestorColonia, "Entrada do gestor");
        verificar(reaberto.listarMembros(aurora.id()).stream().anyMatch(m -> m.getEmail().equals("ana.reis@po.pt")),
                "O gestor vê a alteração feita noutra sessão");
        rejeita(() -> reaberto.listarMembros(horizonte.id()), "Sem acesso");
        rejeita(() -> reaberto.removerMembro(cientista.getId()), "administrador");
        Habitante rui = (Habitante) pessoal.autenticar("rui@po.pt", PASSE);
        verificar(rui.getId() == engenheiro.getId() && rui.getEspecializacao().equals("Robótica"), "Dados do engenheiro");
        Habitante ivo = (Habitante) pessoal.autenticar("ivo@po.pt", PASSE);
        verificar(ivo.getId() == explorador.getId() && ivo.getEspecializacao().isEmpty(), "Dados do explorador");

        admin.removerMembro(gestor.getId());
        verificar(reaberto.getUtilizadorAtual() == null, "Remover o gestor invalida a sua sessão");
        admin.removerMembro(explorador.getId());
        rejeita(() -> pessoal.autenticar("ivo@po.pt", PASSE), "incorretos");
        verificar(admin.listarMembros(horizonte.id()).isEmpty(), "A remoção atualiza os membros");
        admin.removerColonia(horizonte.id());
        Colonia temporaria = admin.criarColonia("Temporária", "Terra");
        admin.removerColonia(temporaria.id());
        reaberto.autenticar("admin@po.pt", PASSE);
        verificar(reaberto.listarColonias().equals(java.util.List.of(aurora)), "Remoções persistentes");
        verificar(reaberto.criarColonia("Estrela", "Mercúrio").id() > temporaria.id(), "IDs nunca reutilizados");
    }

    @FunctionalInterface
    private interface Operacao {
        void executar() throws IOException;
    }

    private static void rejeita(Operacao operacao, String mensagemEsperada) throws IOException {
        try {
            operacao.executar();
        } catch (IllegalArgumentException | IllegalStateException erro) {
            verificar(erro.getMessage().contains(mensagemEsperada), "Motivo da recusa: " + erro.getMessage());
            return;
        }
        throw new AssertionError("Esperava-se uma recusa: " + mensagemEsperada);
    }

    private static void verificar(boolean condicao, String descricao) {
        if (!condicao) {
            throw new AssertionError(descricao);
        }
    }
}
