package gr.aueb.cf.ch2;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει την ηλικία του σε έτη (έστω ακέραιος)
 * και το πρόγραμμα επιστρέφει την ηλικία του σε ημέρες, όπου
 * θεωρούμε ότι ένα έτος είναι 365 ημέρες.
 */

public class YearsToDays {

    public static void main(String[] args) {

        // Δήλωση και αρχικοποίηση μεταβλητών
        Scanner scan = new Scanner(System.in);
        int inputAgeInYears = 0;
        int ageInDays = 0;
        final int DAYS_IN_YEAR = 365;

        // Data Input
        System.out.println("Εισάγετε την ηλικία σας σε έτη");
        inputAgeInYears = scan.nextInt();

        // Process
        ageInDays = inputAgeInYears * DAYS_IN_YEAR;

        // Output
        System.out.printf("Ηλικία σε έτη =%d, Ηλικία σε ήμερες = %d\n", inputAgeInYears, ageInDays);

    }
}
