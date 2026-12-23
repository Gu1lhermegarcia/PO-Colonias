package backend;

// Exemplos para experimentar o programa com as três colónias já preenchidas.
public class DadosTeste {

    public static void carregar(SistemaColonias sistema) {
        if (!sistema.estaVazio()) return;
        Colonia c1 = sistema.criarColonia("Base Ares", "Marte");
        Colonia c2 = sistema.criarColonia("Nova Lisboa", "Europa");
        Colonia c3 = sistema.criarColonia("Horizonte", "Lua");

        Cientista ana = new Cientista("Ana Silva", "ana@colonia.pt", "123", "Biologa", "Astrobiologia");
        Engenheiro rui = new Engenheiro("Rui Costa", "rui@colonia.pt", "123", "Engenheiro", "Mecanica");
        Explorador joao = new Explorador("Joao Dias", "joao@colonia.pt", "123", "Piloto");
        GestorColonia marta = new GestorColonia("Marta Lopes", "marta@colonia.pt", "123");
        Cientista ines = new Cientista("Ines Sousa", "ines@colonia.pt", "123", "Geologa", "Geologia");
        Engenheiro pedro = new Engenheiro("Pedro Lima", "pedro@colonia.pt", "123", "Engenheiro", "Energia");
        Explorador sara = new Explorador("Sara Reis", "sara@colonia.pt", "123", "Piloto");
        GestorColonia tiago = new GestorColonia("Tiago Alves", "tiago@colonia.pt", "123");

        sistema.registarUtilizador(ana, c1);
        sistema.registarUtilizador(rui, c1);
        sistema.registarUtilizador(joao, c2);
        sistema.registarUtilizador(marta, null);
        sistema.registarUtilizador(new Administrador("Admin", "admin@colonia.pt", "admin"), null);
        sistema.registarUtilizador(ines, c2);
        sistema.registarUtilizador(pedro, c3);
        sistema.registarUtilizador(sara, c3);
        sistema.registarUtilizador(tiago, null);

        // Uma missão em cada estado para testar as opções do menu.
        Missao solo = sistema.criarMissao("Solo de Marte", "Recolher amostras de solo", marta, c1);
        solo.adicionarParticipante(ana);
        solo.adicionarParticipante(rui);

        Missao gelo = sistema.criarMissao("Gelo de Europa", "Medir a espessura do gelo", tiago, c2);
        gelo.adicionarParticipante(joao);
        gelo.adicionarParticipante(ines);
        gelo.iniciar();

        Missao energia = sistema.criarMissao("Energia lunar", "Instalar paineis solares", marta, c3);
        energia.adicionarParticipante(pedro);
        energia.adicionarParticipante(sara);
        energia.iniciar();
        energia.concluir();
    }
}
