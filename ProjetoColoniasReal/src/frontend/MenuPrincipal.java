package frontend;

import backend.SistemaColonias;

/** Login: pede email e password e abre o menu do tipo de utilizador. */
public class MenuPrincipal {

    private SistemaColonias sistema;
    private Consola consola;

    public MenuPrincipal(SistemaColonias sistema, Consola consola) {
        this.sistema = sistema;
        this.consola = consola;
    }

    public void mostrar() {
        // TODO: pedir login, chamar sistema.autenticar(...) e abrir o menu certo
    }
}
