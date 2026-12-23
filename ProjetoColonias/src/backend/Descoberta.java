package backend;

import java.io.Serializable;
import java.time.LocalDate;

// Registo de uma descoberta e do participante que a realizou.
public class Descoberta implements Serializable, Identificavel {
    private static final long serialVersionUID = 1L;
    private static int proximoId = 1;

    static int getProximoId() {
        return proximoId;
    }

    static void reporProximoId(int valor) {
        proximoId = valor;
    }

    private final int id;
    private final Missao missao;
    private final Habitante responsavel;
    private final String tipo;
    private final LocalDate data;
    private final String descricao;

    Descoberta(Missao missao, Habitante responsavel, String tipo, LocalDate data, String descricao) {
        if (missao == null || responsavel == null || !missao.participa(responsavel)) {
            throw new IllegalArgumentException("O responsavel deve participar na missao");
        }
        if (tipo == null || tipo.trim().isEmpty() || descricao == null || descricao.trim().isEmpty()) {
            throw new IllegalArgumentException("Tipo e descricao obrigatorios");
        }
        if (data == null || data.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Data em falta ou futura");
        }

        this.id = proximoId++;
        this.missao = missao;
        this.responsavel = responsavel;
        this.tipo = tipo.trim();
        this.data = data;
        this.descricao = descricao.trim();
    }

    @Override
    public int getId() {
        return id;
    }

    public Missao getMissao() {
        return missao;
    }

    public Habitante getResponsavel() {
        return responsavel;
    }

    public String getTipo() {
        return tipo;
    }

    public LocalDate getData() {
        return data;
    }

    public String getDescricao() {
        return descricao;
    }

    public String toString() {
        return id + " - " + tipo + " | " + data + " | " + responsavel.getNome() + " | " + descricao;
    }
}
