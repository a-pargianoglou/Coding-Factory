package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Υλοποιεί ένα μενού με επιλογές
 * και πολλαπλα if- else if - else
 */

public class MultipleIfsApp {

    public static void main(String[] args) {
        Scanner scan = new Scanner (System.in);
        int choice = 0 ;

        while (true) {
            System.out.println("Επιλέξτε μία απο τις παρακάτω επιλογές");
            System.out.println("1. Προβολή προφίλ");
            System.out.println("2. Επεξεργασία προφιλ");
            System.out.println("3. Ρυθμίσεις");
            System.out.println("4. Βοήθεια");
            System.out.println("5. Έξοδος");

            choice = scan.nextInt();

            if (choice == 5) {
                System.out.println("Επιλέξατε έξοδο\n");
                break;
            }

            if (choice < 1 || choice > 5) {
                System.out.println("Μη έγκυρη πηγή\n");
                continue;
            }

            if (choice == 1) {
                System.out.println("Προβολή προφίλ\n");
            } else if (choice == 2) {
                System.out.println("Επεξεργασία προφιλ\n");
            } else if (choice == 3) {
                System.out.println("Ρυθμίσεις\n");
            } else {     // else if choice == 4
                System.out.println("Βοήθεια\n");

            }

        }
    }
}
