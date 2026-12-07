package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει το άθροισμα των
 * βαθμών σε κάποια μαθήματα καθώς
 * και το πλήθος των μαθημάτων και το
 * πρόγραμμα υπολογίζει το μέσο όρο και στη
 * συνέχεια με βάση αυτόν δίνει στο χρήστη το
 * ακόλουθο feedback: 9-10 'Αριστα, 7-8 πολύ καλά,
 * 5-6 καλά, και κάτω απο 5 αποτυχία. Υποθέτουμε ότι
 * οι βαθμοί είναι στην κλίμακα 0-10
 *
 * Data rules:
 * Το άθροισμα των βαθμών δεν μπορεί να είναι αρνητικό αν είναι -1 τότε έξοδος
 * Το πλήθος των μαθημάτων δε μπορεί να είναι αρνητικό ούτε 0
 *
 * Rule (invariant)
 * Ο μέσος όρος πρέπει πάντα να είναι μεταξύ 0-10
 */

public class GradesAppClassVer {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int totalMarks = 0;
        int modulesCount = 0;
        int average = 0;

        while (true) {
            System.out.println("Εισάγετε το άθροισμα των βαθμών");
            totalMarks = scan.nextInt();

            if (totalMarks == -1) {
                System.out.println("Εξοδος..");
                break;
            }

            if (totalMarks < 0) {
                System.out.println("Το άθροισμα των βαθμών πρέπει να είναι θετικός.");
                continue;
            }

            System.out.println(" Παρακαλώ εισάγετε πλήθως μαθημάτων");
            modulesCount = scan.nextInt();

            if (modulesCount <= 0) {
                System.out.println("Το πλήθος των μαθημάτων πρέπει να είναι θετικό");
                continue;
            }

            average = totalMarks / modulesCount;

            if (average < 0 || average > 10) {
                System.out.println("Άκυρος Μέσος Όρος");
                continue;
            }

            if (average >= 9) {
                System.out.printf("Μέσος όρος %d, Άριστα\n", average );
            } else if (average >= 7) {
                System.out.printf("Μέσος όρος %d, Πολύ καλα\n", average);
            } else if (average >= 5) {
                System.out.printf("Μέσος όρος %d, Καλά\n", average);
            } else {
                System.out.printf("Μέσος όρος %d,Αποτυχία\n", average);
            }

        }

    }
}
