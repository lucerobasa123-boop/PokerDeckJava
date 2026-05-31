import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Deck deck = new Deck();

        int option;

        do {

            System.out.println("\n===== DECK DE POKER =====");
            System.out.println("1. Mezclar deck");
            System.out.println("2. Mostrar primera carta");
            System.out.println("3. Sacar carta aleatoria");
            System.out.println("4. Mostrar mano de 5 cartas");
            System.out.println("5. Salir");
            System.out.print("Selecciona una opción: ");

            option = scanner.nextInt();

            switch (option) {

                case 1:
                    deck.shuffle();
                    break;

                case 2:
                    deck.head();
                    break;

                case 3:
                    deck.pick();
                    break;

                case 4:
                    deck.hand();
                    break;

                case 5:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (option != 5);

        scanner.close();
    }
}