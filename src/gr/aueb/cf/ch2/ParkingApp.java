package gr.aueb.cf.ch2;

import java.util.Scanner;

/**
 * Σε ένα χώρο στάθμευσης η πρώτη ώρα κοστίζει 2 ευρώ (200 λεπτά δηλαδή)
 * και κάθε επιπλέον ώρα κοστίζει 1.5 ευρώ (150 λεπτά) Ελάχιστος χρόνος είναι 1 ώρα.
 * Ο χρήστης εισάγει τον αριθμό των ωρών που στάθμευσε και το πρόγραμμα επιστρέφει το συνολικό κόστος
 *
 * Αν για παράδειγμα ο χρήστης εισάγει 6 ώρες, τότε το συνολικό κόστος είναι 9 ευρώ και 50 λεπτά
 */

public class ParkingApp {

    // Δήλωση και αρχικοποίηση μεταβλητών
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int inputHours = 0;
        int euros = 0;
        int cents = 0;
        int totalCostInCents = 0;
        final int FIRST_HOUR_PRICE = 200;
        final int EACH_ADDITIONAL_HOUR_COST = 150;
        final int CENTS_PER_EURO = 100;

        // Data Input
        System.out.println("Παρακαώ εισάγετε αριθμό ωρών στάθμευσης");
        inputHours = scan.nextInt();

        // Process
        totalCostInCents = FIRST_HOUR_PRICE + (inputHours - 1) * EACH_ADDITIONAL_HOUR_COST;
        euros = totalCostInCents / CENTS_PER_EURO;
        cents = totalCostInCents % CENTS_PER_EURO;

        // Εκτπύπωση αποτελεσμάτων
        System.out.printf("Το συνολικό κόστος στάθμευσης είναι %d ευρώ και %d λεπτά%n", euros, cents);

    }
}
