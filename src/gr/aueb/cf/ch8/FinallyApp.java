package gr.aueb.cf.ch8;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Το finally εκτελέιται πάντα, ανεξάρτητα αν το αν δημιουργήθηκε
 * ή οχι μια εξαίρεση. Χρησιμοποιείται για να καθαρίσει πόρους
 * όπως το κλείσιμο αρχείων.
 */
public class FinallyApp {

    public static void main(String[] args) {
        // Scanner scan = new Scanner(System.in);
        int num = 0;

        // try with resources

        try(Scanner scan = new Scanner(System.in)) {
            System.out.println("Εισάγετε έναν ακέραιο αριθμό:");
            num = scan.nextInt();
            System.out.println("Ο αριθμός που εισάγατε είναι: " + num);
        } catch (InputMismatchException e) {
            System.out.println("Σφάλμα: η είσοδος δεν είναι έγκυρος ακέραιος αριθμός");
        }





//        try {
//            System.out.println("Εισάγετε ακέραιο αριθμό");
//            num = scan.nextInt();
//            System.out.println("Ο αριθμός που εισάγατε είναι: " + num);
//        } catch (InputMismatchException e) {
//            System.out.println("Σφάλμα: Η είσοδος δεν είναι έγκυρος ακέραιος αριθμός");
//        } finally {
//            try {
//                if (scan != null) {
//                    scan.close();
//                    System.out.println("Ο scanner έχει κλείσει.");
//                }
//            } catch (Exception e) {
//                System.out.println("Σφάλμα κατά το κλείσιμο τοθυ Scanner: " + e.getMessage());
//            }
//        }
    }
}
