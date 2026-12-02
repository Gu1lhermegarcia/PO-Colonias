package frontend;

import backend.Administrador;
import backend.SistemaColonias;

/** Opções do administrador, tal como o enunciado as lista. */
public class MenuAdministrador {

    private SistemaColonias sistema;
    private Consola consola;
    private Administrador administrador;

    public MenuAdministrador(SistemaColonias sistema, Consola consola, Administrador administrador) {
        this.sistema = sistema;
        this.consola = consola;
        this.administrador = administrador;
    }

    public void mostrar() {
        // TODO: ciclo com as opções do administrador
    }
}
