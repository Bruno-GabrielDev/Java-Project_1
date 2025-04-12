package ExTeam;

public class Main {
    public static void main(String[] args) {
        Team flamengo = new Team("Flamengo", "Rio de Janeiro", "Tite");

        Player jogador1 = new Player("Gabriel Barbosa", 10, "Atacante");
        Player jogador2 = new Player("Bruno Henrique", 27, "Atacante");
        Player jogador3 = new Player("Everton Ribeiro", 7, "Meio-campo");
        Player jogador4 = new Player("Diego Alves", 1, "Goleiro");

        flamengo.addPlayer(jogador1);
        flamengo.addPlayer(jogador2);
        flamengo.addPlayer(jogador3);
        flamengo.addPlayer(jogador4);

        jogador1.setFielded(true);
        jogador2.setFielded(true);
        jogador4.setFielded(true);

        flamengo.setCaptain(jogador3);

        flamengo.substitute(jogador3, jogador2);

        System.out.println("Time: " + flamengo.getName());
        System.out.println("Técnico: " + flamengo.getCoachName());
        System.out.println("Capitão: " + flamengo.getCaptain().getName());

        System.out.println("\nJogadores em campo:");
        Player[] emCampo = flamengo.getFieldedPlayers();
        for (int i = 0; i < emCampo.length; i++) {
            System.out.println(emCampo[i].getStateAsString());
        }

        System.out.println("\nJogadores no banco:");
        Player[] noBanco = flamengo.getOutfieldedPlayers();
        for (int i = 0; i < noBanco.length; i++) {
            System.out.println(noBanco[i].getStateAsString());
        }
    }
}
