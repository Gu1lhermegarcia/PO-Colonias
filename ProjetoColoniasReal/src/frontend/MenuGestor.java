package frontend;

import backend.GestorColonia;
import backend.SistemaColonias;

/** Opções do gestor, tal como o enunciado as lista. */
public class MenuGestor {

    private SistemaColonias sistema;
    private Consola consola;
    private GestorColonia gestor;

    public MenuGestor(SistemaColonias sistema, Consola consola, GestorColonia gestor) {
        this.sistema = sistema;
        this.consola = consola;
        this.gestor = gestor;
    }

    public void mostrar() {
        // TODO: ciclo com as opções do gestor
    }
}
