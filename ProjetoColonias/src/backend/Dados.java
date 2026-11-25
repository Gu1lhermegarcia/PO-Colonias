package backend;

import java.util.LinkedHashMap;
import java.util.Map;

/** Estado de uma leitura ou alteração do ficheiro, com a ordem de registo preservada. */
final class Dados {
    final Map<Integer, Colonia> colonias = new LinkedHashMap<>();
    final Map<Integer, Utilizador> utilizadores = new LinkedHashMap<>();
    private int ultimoId;

    Dados(int ultimoId) {
        if (ultimoId < 0) {
            throw new IllegalArgumentException("Contador de identificadores inválido.");
        }
        this.ultimoId = ultimoId;
    }

    int ultimoId() {
        return ultimoId;
    }

    int novoId() {
        if (ultimoId == Integer.MAX_VALUE) {
            throw new IllegalStateException("Esgotaram-se os identificadores disponíveis.");
        }
        return ++ultimoId;
    }

    Colonia procurarColonia(int id) {
        Colonia colonia = colonias.get(id);
        if (colonia == null) {
            throw new IllegalArgumentException("Colónia inexistente.");
        }
        return colonia;
    }

    void guardarColonia(Colonia colonia) {
        for (Colonia existente : colonias.values()) {
            if (existente.id() != colonia.id() && existente.nome().equalsIgnoreCase(colonia.nome())) {
                throw new IllegalArgumentException("Já existe uma colónia com esse nome.");
            }
        }
        colonias.put(colonia.id(), colonia);
    }

    void guardarUtilizador(Utilizador utilizador) {
        if (utilizador instanceof MembroColonia membro) {
            procurarColonia(membro.getIdColonia());
        }
        for (Utilizador existente : utilizadores.values()) {
            if (existente.getId() != utilizador.getId() && existente.getEmail().equals(utilizador.getEmail())) {
                throw new IllegalArgumentException("O email já está associado a outro utilizador.");
            }
        }
        utilizadores.put(utilizador.getId(), utilizador);
    }
}
