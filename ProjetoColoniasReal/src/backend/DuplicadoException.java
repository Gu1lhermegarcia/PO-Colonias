package backend;

/** Email ou colónia repetidos. */
public class DuplicadoException extends Exception {

    public DuplicadoException(String mensagem) {
        super(mensagem);
    }
}
