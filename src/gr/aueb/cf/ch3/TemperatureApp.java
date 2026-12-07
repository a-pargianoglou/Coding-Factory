package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει εναν ακέραιο που
 * συμβολίζει θερμοκρασία. Το πρόγραμμα
 * αποφασίζει αν η θερμοκρασία είναι < 0 ή οχι
 * και αποθηκεύει το αποτέλεσμα σε μια
 * μεταβλητή boolean έστω isTempBelowZero.
 */

public class TemperatureApp {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int temperature = 0;
        boolean isTempBelowZero = false;

        System.out.println("Εισάγετε τη θερμοκρασία (ακέραια τιμη)");
        temperature = scan.nextInt();

        isTempBelowZero = temperature < 0;

        System.out.println("Η θερμοκρασία είναι κάτω απο το μηδεν:" + isTempBelowZero);
    }
}
