package frontend;

import backend.Habitante;
import backend.SistemaColonias;

/** Opções do habitante, tal como o enunciado as lista. */
public class MenuHabitante {

    private SistemaColonias sistema;
    private Consola consola;
    private Habitante habitante;

    public MenuHabitante(SistemaColonias sistema, Consola consola, Habitante habitante) {
        this.sistema = sistema;
        this.consola = consola;
        this.habitante = habitante;
    }

    public void mostrar() {
        // TODO: ciclo com as opções do habitante
    }
}
