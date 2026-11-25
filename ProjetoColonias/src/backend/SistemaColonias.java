package backend;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.function.Function;

/** Operações disponíveis numa sessão. Cada alteração é gravada antes de devolver o resultado. */
public final class SistemaColonias {
    private final Repositorio repositorio;
    private int idSessao;

    public SistemaColonias(Path ficheiro) {
        repositorio = new Repositorio(ficheiro);
    }

    public boolean precisaDeAdministrador() throws IOException {
        return repositorio.ler().utilizadores.isEmpty();
    }

    public void criarAdministradorInicial(String nome, String email, char[] palavraPasse) throws IOException {
        repositorio.alterar(dados -> {
            if (!dados.utilizadores.isEmpty()) {
                throw new IllegalStateException("O administrador inicial já foi criado.");
            }
            dados.guardarUtilizador(new Administrador(dados.novoId(), nome, email, Credencial.criar(palavraPasse)));
            return null;
        });
    }

    public Utilizador autenticar(String email, char[] palavraPasse) throws IOException {
        terminarSessao();
        String endereco = Validacao.email(email);
        for (Utilizador utilizador : repositorio.ler().utilizadores.values()) {
            if (utilizador.getEmail().equals(endereco) && utilizador.credencial().aceita(palavraPasse)) {
                idSessao = utilizador.getId();
                return utilizador;
            }
        }
        throw new IllegalArgumentException("Email ou palavra-passe incorretos.");
    }

    public void terminarSessao() {
        idSessao = 0;
    }

    public Utilizador getUtilizadorAtual() throws IOException {
        if (idSessao == 0) {
            return null;
        }
        return repositorio.ler().utilizadores.get(idSessao);
    }

    private Utilizador exigirSessao(Dados dados) {
        Utilizador atual = dados.utilizadores.get(idSessao);
        if (atual == null) {
            throw new IllegalStateException("Inicie sessão para continuar.");
        }
        return atual;
    }

    private void exigirAdministrador(Dados dados) {
        if (!(exigirSessao(dados) instanceof Administrador)) {
            throw new IllegalStateException("Esta operação requer um administrador.");
        }
    }

    private <T> T alterarComoAdministrador(Function<Dados, T> operacao) throws IOException {
        return repositorio.alterar(dados -> {
            exigirAdministrador(dados);
            return operacao.apply(dados);
        });
    }

    public List<Colonia> listarColonias() throws IOException {
        Dados dados = repositorio.ler();
        exigirAdministrador(dados);
        return List.copyOf(dados.colonias.values());
    }

    public Colonia consultarColonia(int id) throws IOException {
        Dados dados = repositorio.ler();
        Utilizador atual = exigirSessao(dados);
        if (atual instanceof MembroColonia membro && membro.getIdColonia() != id) {
            throw new IllegalStateException("Só pode consultar a sua colónia.");
        }
        return dados.procurarColonia(id);
    }

    public Colonia criarColonia(String nome, String planeta) throws IOException {
        return alterarComoAdministrador(dados -> {
            Colonia nova = new Colonia(dados.novoId(), nome, planeta);
            dados.guardarColonia(nova);
            return nova;
        });
    }

    public Colonia editarColonia(int id, String nome, String planeta) throws IOException {
        return alterarComoAdministrador(dados -> {
            dados.procurarColonia(id);
            Colonia editada = new Colonia(id, nome, planeta);
            dados.guardarColonia(editada);
            return editada;
        });
    }

    public void removerColonia(int id) throws IOException {
        alterarComoAdministrador(dados -> {
            dados.procurarColonia(id);
            if (!membrosDaColonia(dados, id).isEmpty()) {
                throw new IllegalStateException("A colónia ainda tem habitantes ou gestores.");
            }
            dados.colonias.remove(id);
            return null;
        });
    }

    public Habitante adicionarHabitante(int idColonia, String nome, String email, char[] palavraPasse,
                                       Profissao profissao, String especializacao) throws IOException {
        return alterarComoAdministrador(dados -> {
            Habitante habitante = new Habitante(dados.novoId(), nome, email, Credencial.criar(palavraPasse),
                    idColonia, profissao, especializacao);
            dados.guardarUtilizador(habitante);
            return habitante;
        });
    }

    public GestorColonia adicionarGestor(int idColonia, String nome, String email, char[] palavraPasse)
            throws IOException {
        return alterarComoAdministrador(dados -> {
            GestorColonia gestor = new GestorColonia(dados.novoId(), nome, email, Credencial.criar(palavraPasse), idColonia);
            dados.guardarUtilizador(gestor);
            return gestor;
        });
    }

    public void removerMembro(int id) throws IOException {
        alterarComoAdministrador(dados -> {
            if (!(dados.utilizadores.get(id) instanceof MembroColonia)) {
                throw new IllegalArgumentException("Indique o ID de um habitante ou gestor existente.");
            }
            dados.utilizadores.remove(id);
            return null;
        });
    }

    // A lista é obtida a partir da colónia de cada membro, inclusive após uma remoção.
    private static List<MembroColonia> membrosDaColonia(Dados dados, int idColonia) {
        return dados.utilizadores.values().stream()
                .filter(MembroColonia.class::isInstance)
                .map(MembroColonia.class::cast)
                .filter(membro -> membro.getIdColonia() == idColonia)
                .toList();
    }

    public List<MembroColonia> listarMembros(int idColonia) throws IOException {
        Dados dados = repositorio.ler();
        Utilizador atual = exigirSessao(dados);
        if (!(atual instanceof Administrador)
                && !(atual instanceof GestorColonia gestor && gestor.getIdColonia() == idColonia)) {
            throw new IllegalStateException("Sem acesso à lista de membros desta colónia.");
        }
        dados.procurarColonia(idColonia);
        return membrosDaColonia(dados, idColonia);
    }

    public Habitante editarDadosPessoais(String nome, String email) throws IOException {
        return repositorio.alterar(dados -> {
            if (!(exigirSessao(dados) instanceof Habitante habitante)) {
                throw new IllegalStateException("Esta operação requer um habitante.");
            }
            Habitante editado = habitante.comDadosPessoais(nome, email);
            dados.guardarUtilizador(editado);
            return editado;
        });
    }
}
