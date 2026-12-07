package gr.aueb.cf.ch2;
/*
* Ο χρήστης εισάγει 2 ακεραίους απο το standard input stdin
* και υπολογιζει το άθροισμα και το εκτυπώνει.
 */

import java.util.Scanner;

public class AddScannerApp {
    public static void main(String[] args) {

        // Δήλωση και Αρχικοποίηση των μεταβλητών
        Scanner scan = new Scanner(System.in);     // standard input είναι το keyboard
        int num1 = 0;
        int num2 = 0;
        int sum = 0;

        // Input
        System.out.println("Εισάγετε δύο ακεραίους");
        num1 = scan.nextInt();
        num2 = scan.nextInt();

        // Process - Επεξεργασία δεδομένων
        sum = num1 + num2;

        //Εκτύπωση αποτελεσμάτων
        System.out.printf("Το άθροισμα των %d και %d είναι %d\n", num1, num2, sum);
    }
}
