package gr.aueb.cf.ch3;

/*
* Εμφανίζει ένα μενού επιλογών στον χρήστη
* Μέχρι ο χρήστης να επιλέξει 5 (εξοδος)
 */

import java.util.Scanner;

public class DoMenu {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("Επιλέξτε μια απο τις παρακάτω επιλογές:");
            System.out.println("1. Εισαγωγή προιόντος");
            System.out.println("2. Ενημέρωση προιόντος");
            System.out.println("3. Διαγραφή προιόντος");
            System.out.println("4. Αναζήτηση προιόντος");
            System.out.println("5. Έξοδος");
            choice = scan.nextInt();
        } while (choice!= 5);

        System.out.println("Ευχαριστούμε για την επιλογή χρήσης του app");
    }
}
