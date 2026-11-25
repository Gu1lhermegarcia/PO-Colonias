package backend;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.function.Function;

final class Repositorio {
    private static final String FORMATO = "PO-COLONIAS-1";
    private final Path ficheiro;

    Repositorio(Path ficheiro) {
        this.ficheiro = ficheiro.toAbsolutePath().normalize();
    }

    Dados ler() throws IOException {
        try (var entrada = new DataInputStream(new BufferedInputStream(Files.newInputStream(ficheiro)))) {
            if (!FORMATO.equals(entrada.readUTF())) {
                throw new IOException("Formato de ficheiro desconhecido.");
            }
            Dados dados = new Dados(entrada.readInt());
            int numeroColonias = lerContagem(entrada);
            for (int i = 0; i < numeroColonias; i++) {
                int id = lerId(entrada, dados);
                dados.guardarColonia(new Colonia(id, entrada.readUTF(), entrada.readUTF()));
            }
            int numeroUtilizadores = lerContagem(entrada);
            for (int i = 0; i < numeroUtilizadores; i++) {
                dados.guardarUtilizador(lerUtilizador(entrada, dados));
            }
            long administradores = dados.utilizadores.values().stream().filter(Administrador.class::isInstance).count();
            if (administradores != 1 || entrada.read() != -1) {
                throw new IOException("Conteúdo inválido no ficheiro de dados.");
            }
            return dados;
        } catch (NoSuchFileException ausente) {
            return new Dados(0);
        } catch (EOFException | IllegalArgumentException erro) {
            throw new IOException("O ficheiro de dados está incompleto ou contém registos inválidos.", erro);
        }
    }

    private static int lerContagem(DataInputStream entrada) throws IOException {
        int contagem = entrada.readInt();
        if (contagem < 0) {
            throw new IOException("Número de registos inválido.");
        }
        return contagem;
    }

    private static int lerId(DataInputStream entrada, Dados dados) throws IOException {
        int id = entrada.readInt();
        if (id <= 0 || id > dados.ultimoId() || dados.colonias.containsKey(id) || dados.utilizadores.containsKey(id)) {
            throw new IOException("Identificador inválido ou repetido no ficheiro de dados.");
        }
        return id;
    }

    private static Utilizador lerUtilizador(DataInputStream entrada, Dados dados) throws IOException {
        int id = lerId(entrada, dados);
        String nome = entrada.readUTF();
        String email = entrada.readUTF();
        Credencial credencial = Credencial.ler(entrada);
        return switch (entrada.readUTF()) {
            case "Administrador" -> new Administrador(id, nome, email, credencial);
            case "Gestor" -> new GestorColonia(id, nome, email, credencial, entrada.readInt());
            case "Habitante" -> new Habitante(id, nome, email, credencial, entrada.readInt(),
                    Profissao.valueOf(entrada.readUTF()), entrada.readUTF());
            default -> throw new IOException("Tipo de utilizador desconhecido.");
        };
    }

    /* Cada escrita relê o estado sob bloqueio. Uma segunda instância não perde a alteração da primeira. */
    <T> T alterar(Function<Dados, T> operacao) throws IOException {
        Files.createDirectories(ficheiro.getParent());
        Path caminhoBloqueio = ficheiro.resolveSibling(ficheiro.getFileName() + ".lock");
        try (FileChannel canal = FileChannel.open(caminhoBloqueio, StandardOpenOption.CREATE, StandardOpenOption.WRITE);
             FileLock bloqueio = canal.tryLock()) {
            if (bloqueio == null) {
                throw new IOException("Outra sessão está a guardar dados. Volte a tentar.");
            }
            Dados dados = ler();
            T resultado = operacao.apply(dados);
            gravar(dados);
            return resultado;
        } catch (OverlappingFileLockException erro) {
            throw new IOException("Outra sessão está a guardar dados. Volte a tentar.", erro);
        }
    }

    private void gravar(Dados dados) throws IOException {
        Path temporario = Files.createTempFile(ficheiro.getParent(), "colonias-", ".tmp");
        try {
            try (var saida = new DataOutputStream(new BufferedOutputStream(Files.newOutputStream(temporario)))) {
                saida.writeUTF(FORMATO);
                saida.writeInt(dados.ultimoId());
                saida.writeInt(dados.colonias.size());
                for (Colonia colonia : dados.colonias.values()) {
                    saida.writeInt(colonia.id());
                    saida.writeUTF(colonia.nome());
                    saida.writeUTF(colonia.planeta());
                }
                saida.writeInt(dados.utilizadores.size());
                for (Utilizador utilizador : dados.utilizadores.values()) {
                    escreverUtilizador(saida, utilizador);
                }
            }
            Files.move(temporario, ficheiro, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temporario);
        }
    }

    private static void escreverUtilizador(DataOutputStream saida, Utilizador utilizador) throws IOException {
        saida.writeInt(utilizador.getId());
        saida.writeUTF(utilizador.getNome());
        saida.writeUTF(utilizador.getEmail());
        utilizador.credencial().escrever(saida);
        if (utilizador instanceof Habitante habitante) {
            saida.writeUTF("Habitante");
            saida.writeInt(habitante.getIdColonia());
            saida.writeUTF(habitante.getProfissao().name());
            saida.writeUTF(habitante.getEspecializacao());
        } else if (utilizador instanceof GestorColonia gestor) {
            saida.writeUTF("Gestor");
            saida.writeInt(gestor.getIdColonia());
        } else if (utilizador instanceof Administrador) {
            saida.writeUTF("Administrador");
        } else {
            throw new IOException("Tipo de utilizador desconhecido.");
        }
    }
}
