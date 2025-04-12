package ExTeam;

public class Player {
    private String name;
    private int number;
    private String position;
    private boolean isFielded;
    private Team team;

    public Player(String name, int number, String position) {
        this.name = name;
        this.number = number;
        this.position = position;
        this.isFielded = false;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public boolean isFielded() {
        return isFielded;
    }

    public void setFielded(boolean isFielded) {
        this.isFielded = isFielded;
    }

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }

    public String getStateAsString() {
        return "Player: " + name + " (#" + number + "), Position: " + position +
                ", Status: " + (isFielded ? "Em campo" : "No banco");
    }
}
