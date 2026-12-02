package backend;

import java.io.Serializable;
import java.time.LocalDate;

public class Descoberta implements Serializable {

    private static int proximoId = 1;

    private int id;
    private Missao missao;
    private Habitante responsavel;
    private String tipo;
    private LocalDate data;
    private String descricao;

    public Descoberta(Missao missao, Habitante responsavel, String tipo, LocalDate data, String descricao) throws DadosInvalidosException {
        // TODO: lançar exceção se o responsável não fizer parte da equipa da missão
        this.id = proximoId++;
        this.missao = missao;
        this.responsavel = responsavel;
        this.tipo = tipo;
        this.data = data;
        this.descricao = descricao;
    }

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

    /** Usar depois de carregar o ficheiro, para não repetir ids. */
    public static void atualizarProximoId(int maiorIdExistente) {
        // TODO
    }

    @Override
    public String toString() {
        // TODO
        return super.toString();
    }
}
