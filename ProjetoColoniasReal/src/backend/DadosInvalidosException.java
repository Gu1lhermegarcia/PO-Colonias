package backend;

/** Campos vazios, email inválido, mudança de estado inválida, etc. */
public class DadosInvalidosException extends Exception {

    public DadosInvalidosException(String mensagem) {
        super(mensagem);
    }
}
