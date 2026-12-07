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
 * Το άθροισμα των βαθμών δεν μπορεί να είναι αρνητικό αν είναι 0 τότε έξοδος
 * Το πλήθος των μαθημάτων δε μπορεί να είναι αρνητικό ούτε 0
 *
 * Rule (invariant)
 * Ο μέσος όρος πρέπει πάντα να είναι μεταξύ 0-10
 */

public class GradesApp {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int grade = 0;
        int subject = 0;
        int totalValue =0;

        while(true) {

            System.out.println("Παρακαλώ εισάγετε το άθροισμα των βαθμών σας");
            grade = scan.nextInt();

            if (grade == 0) {
                System.out.println("Έξοδος απο το πρόγραμμα");
                break;
            }

            if (grade < 0) {
                System.out.println("Το άθροισμα δε μπορεί να είναι αρνητικό");
                continue;
            }

            System.out.println("Παρακαλώ εισάγετε το πλήθος των μαθημάτων σας");
            subject = scan.nextInt();

            if (subject <= 0) {
                System.out.println("Το πλήθος δε μπορεί να είναι αρνητικό");
                continue;
            }

             totalValue = grade / subject;

            if (totalValue < 0 || totalValue > 10) {
                System.out.println("Άκυρη τιμή Μ.Ο");
            } else if(totalValue == 10 || totalValue == 9) {
                System.out.printf("Μέσος όρος %d, Άριστα\n", totalValue);;
            } else if (totalValue == 8 || totalValue == 7) {
                System.out.printf("Μέσος όρος %d, πολύ καλά\n", totalValue);
            }else if (totalValue == 6 || totalValue == 5) {
                System.out.printf("Μέσος όρος %d, καλα\n", totalValue);
            } else {
                System.out.printf("Μέσος όρος %d, αποτυχία\n", totalValue);
            }




        }


    }
}
