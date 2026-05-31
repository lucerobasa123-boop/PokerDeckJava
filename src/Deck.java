import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Deck {

    private ArrayList<Card> deck;
    private ArrayList<Card> discardedCards;

    public Deck() {

        deck = new ArrayList<>();
        discardedCards = new ArrayList<>();

        String[] palos = {"Tréboles", "Corazones", "Picas", "Diamantes"};
        String[] valores = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};

        for (String palo : palos) {

            String color;

            if (palo.equals("Corazones") || palo.equals("Diamantes")) {
                color = "Rojo";
            } else {
                color = "Negro";
            }

            for (String valor : valores) {
                deck.add(new Card(palo, color, valor));
            }
        }
    }

    public void shuffle() {
        Collections.shuffle(deck);
        System.out.println("Se mezcló el Deck.");
    }

    public void head() {

        if (deck.isEmpty()) {
            System.out.println("No hay cartas disponibles.");
            return;
        }

        Card card = deck.remove(0);

        System.out.println(card);
        System.out.println("Quedan " + deck.size() + " cartas en deck");
    }

    public void pick() {

        if (deck.isEmpty()) {
            System.out.println("No hay cartas disponibles.");
            return;
        }

        Random random = new Random();

        int index = random.nextInt(deck.size());

        Card card = deck.remove(index);

        System.out.println(card);
        System.out.println("Quedan " + deck.size() + " cartas en deck");
    }

    public void hand() {

        if (deck.size() < 5) {
            System.out.println("No hay suficientes cartas.");
            return;
        }

        for (int i = 0; i < 5; i++) {

            Card card = deck.remove(0);

            System.out.println(card);
        }

        System.out.println("Quedan " + deck.size() + " cartas en deck");
    }
}