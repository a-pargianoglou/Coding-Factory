package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Εναλλακτικό της Do ... While
 * με while (true)
 */

public class DoMenu2 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int choice = 0;

        while (true) {
                System.out.println("Επιλέξτε μια απο τις παρακάτω επιλογές:");
                System.out.println("1. Εισαγωγή προιόντος");
                System.out.println("2. Ενημέρωση προιόντος");
                System.out.println("3. Διαγραφή προιόντος");
                System.out.println("4. Αναζήτηση προιόντος");
                System.out.println("5. Έξοδος");
                choice = scan.nextInt();

                if (choice == 5) {
                    break;
                }

        }
        System.out.println("Ευχαριστούμε για την επιλογή χρήσης του app");
    }
}
