package ExCard;

public class Deck {
    private Card[] cards;
    private int numCards;

    public Deck() {
        this.cards = new Card[52];
        this.numCards = 0;
        String[] suits = {"Copas", "Espadas", "Ouros", "Paus"};

        int index = 0;
        for (String suit : suits) {
            for (Rank rank : Rank.values()) {
                cards[index] = new Card(suit, rank);
                index++;
            }
        }
        numCards = 52;
    }

    public Card drawCard() {
        if (numCards == 0) {
            return null;
        }
        Card card = cards[numCards - 1];
        cards[numCards - 1] = null;
        numCards--;
        card.setVisible(true);
        return card;
    }

    public Card[] drawCards(int numCards) {
        if (numCards > this.numCards) {
            numCards = this.numCards;
        }
        Card[] drawnCards = new Card[numCards];
        for (int i = 0; i < numCards; i++) {
            drawnCards[i] = cards[this.numCards - 1 - i];
            cards[this.numCards - 1 - i] = null;
        }
        this.numCards -= numCards;
        for (Card card : drawnCards) {
            card.setVisible(true);
        }
        return drawnCards;
    }

    public String toString() {
        return "Baralho com " + numCards + " cartas";
    }
}