package gr.aueb.cf.ch8;

import java.util.Scanner;

/**
 * Το {@link java.util.InputMismatchException} δημιουργείται όταν η είσοδος
 * δέν ταιρίαζει με το αναμενόμενο τύπο δεδομένων. Για παράδειγμα, αν
 * ζητησουμε από τον χρήστη να εισάγει έναν ακέραιο και ο χρήστης εισάγει
 * ένα String που δεν είναι ακέραιος.
 */
public class InputExceptionApp {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = 0;

        System.out.println("Εισάγετε έναν ακέραιο");

        if (!scan.hasNextInt()) {   // State check στον Scanner
            System.out.println("Σφάλμα: Η είσοδος δεν είναι έγκυρος ακέραιος αριθμός");
        }

        num = scan.nextInt();

        System.out.println("Ο αριθμός που εισάγατε είναι : " + num);
    }
}
