package ExTeam;

public class Team {
    private String name;
    private String baseLocation;
    private String coachName;
    private Player[] players;
    private int playerCount;
    private Player captain;
    private static final int MAX_PLAYERS = 23;

    public Team(String name, String baseLocation, String coachName) {
        this.name = name;
        this.baseLocation = baseLocation;
        this.coachName = coachName;
        this.players = new Player[MAX_PLAYERS];
        this.playerCount = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBaseLocation() {
        return baseLocation;
    }

    public void setBaseLocation(String baseLocation) {
        this.baseLocation = baseLocation;
    }

    public String getCoachName() {
        return coachName;
    }

    public void setCoachName(String coachName) {
        this.coachName = coachName;
    }

    public Player[] getPlayers() {
        Player[] result = new Player[playerCount];
        System.arraycopy(players, 0, result, 0, playerCount);
        return result;
    }

    public Player getCaptain() {
        return captain;
    }

    public void addPlayer(Player player) {
        if (playerCount < MAX_PLAYERS) {
            players[playerCount++] = player;
            player.setTeam(this);
        }
    }

    public void removePlayer(Player player) {
        for (int i = 0; i < playerCount; i++) {
            if (players[i] == player) {
                player.setTeam(null);

                if (player == captain) {
                    captain = null;
                }

                for (int j = i; j < playerCount - 1; j++) {
                    players[j] = players[j + 1];
                }
                players[--playerCount] = null;
                break;
            }
        }
    }

    public void substitute(Player substitute, Player starter) {
        boolean containsSubstitute = false;
        boolean containsStarter = false;

        for (int i = 0; i < playerCount; i++) {
            if (players[i] == substitute) containsSubstitute = true;
            if (players[i] == starter) containsStarter = true;
        }

        if (containsSubstitute && containsStarter) {
            starter.setFielded(false);
            substitute.setFielded(true);
        }
    }

    public void setCaptain(Player captain) {
        boolean containsCaptain = false;

        for (int i = 0; i < playerCount; i++) {
            if (players[i] == captain) {
                containsCaptain = true;
                break;
            }
        }

        if (containsCaptain) {
            this.captain = captain;
        }
    }

    public Player[] getFieldedPlayers() {
        int count = 0;

        for (int i = 0; i < playerCount; i++) {
            if (players[i].isFielded()) {
                count++;
            }
        }

        Player[] fieldedPlayers = new Player[count];

        int index = 0;
        for (int i = 0; i < playerCount; i++) {
            if (players[i].isFielded()) {
                fieldedPlayers[index++] = players[i];
            }
        }

        return fieldedPlayers;
    }


    public Player[] getOutfieldedPlayers() {
        int count = 0;

        for (int i = 0; i < playerCount; i++) {
            if (!players[i].isFielded()) {
                count++;
            }
        }

        Player[] benchPlayers = new Player[count];


        int index = 0;
        for (int i = 0; i < playerCount; i++) {
            if (!players[i].isFielded()) {
                benchPlayers[index++] = players[i];
            }
        }

        return benchPlayers;
    }
}