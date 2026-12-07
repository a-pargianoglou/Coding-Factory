package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει αριθμητή και παρανομαστή
 * για να εκτελέσει μια διαίρεση.
 * Αν ο παρανομαστής είναι 0 δεν μπορεί να εκτελεστεί η διαίρεση
 * και ο χρήστης πρέπει να λάβει κατάλληλο μήνυμα και να
 * του δοθεί η ευκαιρία να ξαναπροσπαθήσει.
 *
 * Αν ο αριθμητής είναι 0 τότε αυτό σημαίνει έξοδος απο το πρόγραμμα.
 */

public class DivisionApp {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int numerator = 0;
        int denominator = 0;
        int result = 0;

        while (true) {

            // Data input & validation
            System.out.println(" Εισάγετε αριθμητή");
            numerator = scan.nextInt();

            if (numerator == 0) {
                System.out.println("Έξοδος απο το πρόγραμμα.");
                break;
            }

            System.out.println(" Εισάγετε τον παρανομαστή");
            denominator = scan.nextInt();

            if (denominator == 0) {
                System.out.println("Ο παρανομαστής δε μπορεί να είναι 0. Προσπαθήστε ξανα");
                continue;
            }

            // Process
            result = numerator / denominator;
            System.out.printf(" Το αποτέλεσμα της διαίρεσης %d / %d = %d%n", numerator, denominator, result);
        }
    }
}
