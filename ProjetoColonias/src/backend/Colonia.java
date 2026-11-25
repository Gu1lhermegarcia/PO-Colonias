package backend;

public record Colonia(int id, String nome, String planeta) {
    public Colonia {
        if (id <= 0) {
            throw new IllegalArgumentException("ID de colónia inválido.");
        }
        nome = Validacao.texto(nome, "nome da colónia");
        planeta = Validacao.texto(planeta, "planeta");
    }
}
