package gr.aueb.cf.ch8;

import java.util.Scanner;

/**
 * Χειρίζεται το ArithmeticException με
 * τη χρήση try-catch.
 */
public class Arithmetic2App {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int result = 0;

        try {
            System.out.println("Εισάγετε δύο ακεραίους");
            num1 = scan.nextInt();
            num2 = scan.nextInt();

            result = num1 / num2;
            System.out.println("Το αποτέλεσμα είναι : " + result);
        } catch (ArithmeticException e) {
            System.out.println("Σφάλμα: Δε μπορεί να γίνει διαίρεση με το μηδέν");
        }
    }
}
