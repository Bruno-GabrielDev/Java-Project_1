package ExCard;

public class Main {
    public static void main(String[] args) {
        Deck deck = new Deck();
        System.out.println(deck);

        Card card = deck.drawCard();
        System.out.println(card);

        Card[] cards = deck.drawCards(5);
        for (Card c : cards) {
            System.out.println(c);
        }

        System.out.println(deck);
    }
}
