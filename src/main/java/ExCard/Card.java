package ExCard;

public class Card {
    private String suit;
    private Rank rank;
    private boolean isVisible;

    public Card(String suit, Rank rank) {
        this.suit = suit;
        this.rank = rank;
        this.isVisible = false;
    }

    public String getSuit() {
        return suit;
    }

    public Rank getRank() {
        return rank;
    }

    public boolean isVisible() {
        return isVisible;
    }

    public void setVisible(boolean visible) {
        isVisible = visible;
    }

    @Override
    public String toString() {
        return rank + " de " + suit + (isVisible ? " (visível)" : " (encoberta)");
    }
}