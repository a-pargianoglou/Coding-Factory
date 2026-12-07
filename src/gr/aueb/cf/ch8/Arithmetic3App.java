package gr.aueb.cf.ch8;

import java.util.Scanner;

/**
 * Exception handling με state checking.
 * Το πρόγραμμα ζητάει απο το χρήστη να εισάγει δύο ακεράιους
 * και στη συνέχεια εκτελεί τη διάιρεση του πρώτου με το δεύτερο.
 * Κάνουμε state checking για να αποφύγουμε το ArithmeticException
 */
public class Arithmetic3App {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int result = 0;

        System.out.println("Παρακαλώ εισάγετε δύο ακεραίους:");
        num1 = scan.nextInt();
        num2 = scan.nextInt();

        result = num1 / num2;

        if (num2 == 0) {
            System.out.println("Σφάλμα: Δε μπορεί να γίνει διαίρεση με το μηδέν.");
        } else {
            result = num1 / num2;
            System.out.println("Το αποτέλεσμα είναι " + result);
        }
    }
}
