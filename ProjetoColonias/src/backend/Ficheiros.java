package backend;

import java.io.*;
import java.nio.file.*;

// Guarda o sistema inteiro para preservar as ligações entre os objetos.
public class Ficheiros {
    private static final Path DADOS = Paths.get("colonias.dat");

    public static void guardar(SistemaColonias sistema) throws IOException {
        Path temporario = Paths.get("colonias.dat.tmp");
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(temporario))) {
            // Os contadores static não são gravados por writeObject.
            out.writeInt(Utilizador.getProximoId());
            out.writeInt(Colonia.getProximoId());
            out.writeInt(Missao.getProximoId());
            out.writeInt(Descoberta.getProximoId());
            out.writeObject(sistema);
        }
        // Só substitui a gravação anterior depois de fechar o novo ficheiro.
        Files.move(temporario, DADOS, StandardCopyOption.REPLACE_EXISTING);
    }

    public static SistemaColonias carregar() throws IOException, ClassNotFoundException {
        if (Files.notExists(DADOS)) return null;

        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(DADOS))) {
            // Limita a leitura aos tipos usados pelo projeto.
            in.setObjectInputFilter(ObjectInputFilter.Config.createFilter(
                    "maxdepth=100;maxrefs=200000;maxarray=200000;backend.*;java.util.ArrayList;"
                    + "java.lang.Object;java.lang.Enum;java.time.Ser;java.time.LocalDate;!*"));
            int utilizador = in.readInt();
            int colonia = in.readInt();
            int missao = in.readInt();
            int descoberta = in.readInt();
            Object dados = in.readObject();
            if (!(dados instanceof SistemaColonias) || utilizador < 1 || colonia < 1
                    || missao < 1 || descoberta < 1) {
                throw new IOException("Dados invalidos");
            }
            Utilizador.reporProximoId(utilizador);
            Colonia.reporProximoId(colonia);
            Missao.reporProximoId(missao);
            Descoberta.reporProximoId(descoberta);
            return (SistemaColonias) dados;
        }
    }
}
