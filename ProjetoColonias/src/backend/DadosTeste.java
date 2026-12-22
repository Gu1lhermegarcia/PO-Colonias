package backend;

import java.util.ArrayList;

public class DadosTeste {

    public static void carregar(ArrayList<Colonia> colonias, ArrayList<Utilizador> utilizadores,
                                ArrayList<Missao> missoes) {
        Colonia c1 = new Colonia("Base Ares", "Marte");
        Colonia c2 = new Colonia("Nova Lisboa", "Europa");
        Colonia c3 = new Colonia("Horizonte", "Lua");
        colonias.add(c1);
        colonias.add(c2);
        colonias.add(c3);

        Cientista ana = new Cientista("Ana Silva", "ana@colonia.pt", "123", "Biologa", "Astrobiologia");
        Engenheiro rui = new Engenheiro("Rui Costa", "rui@colonia.pt", "123", "Engenheiro", "Mecanica");
        Explorador joao = new Explorador("Joao Dias", "joao@colonia.pt", "123", "Piloto");
        GestorColonia marta = new GestorColonia("Marta Lopes", "marta@colonia.pt", "123");
        Cientista ines = new Cientista("Ines Sousa", "ines@colonia.pt", "123", "Geologa", "Geologia");
        Engenheiro pedro = new Engenheiro("Pedro Lima", "pedro@colonia.pt", "123", "Engenheiro", "Energia");
        Explorador sara = new Explorador("Sara Reis", "sara@colonia.pt", "123", "Piloto");
        GestorColonia tiago = new GestorColonia("Tiago Alves", "tiago@colonia.pt", "123");

        utilizadores.add(ana);
        utilizadores.add(rui);
        utilizadores.add(joao);
        utilizadores.add(marta);
        utilizadores.add(new Administrador("Admin", "admin@colonia.pt", "admin"));
        utilizadores.add(ines);
        utilizadores.add(pedro);
        utilizadores.add(sara);
        utilizadores.add(tiago);

        c1.adicionarHabitante(ana);
        c1.adicionarHabitante(rui);
        c2.adicionarHabitante(joao);
        c2.adicionarHabitante(ines);
        c3.adicionarHabitante(pedro);
        c3.adicionarHabitante(sara);

        Missao solo = new Missao("Solo de Marte", "Recolher amostras de solo", marta);
        solo.adicionarParticipante(ana);
        solo.adicionarParticipante(rui);
        missoes.add(solo);

        Missao gelo = new Missao("Gelo de Europa", "Medir a espessura do gelo", tiago);
        gelo.adicionarParticipante(joao);
        gelo.adicionarParticipante(ines);
        gelo.iniciar();
        missoes.add(gelo);

        Missao energia = new Missao("Energia lunar", "Instalar paineis solares", marta);
        energia.adicionarParticipante(pedro);
        energia.adicionarParticipante(sara);
        energia.iniciar();
        energia.concluir();
        missoes.add(energia);
    }
}
