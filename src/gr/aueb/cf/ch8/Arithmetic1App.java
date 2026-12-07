package gr.aueb.cf.ch8;

import java.util.Scanner;

/**
 * Το πρόγραμμα διαβάζει δύο ακεραίους και στη συνέχεια εκτελεί
 * τη διαίρεση του πρώτου με το δεύτερο. Αν ο δεύτερος ακέραιος είναι μηδεν,
 * τότε αποτυγχάνει η διάιρεση και δημιουργείται ένα {@link ArithmeticException}
 * Δημιουργείται ένα {@link ArithmeticException}
 * χωρίς να το χειριστούμε
 */
public class Arithmetic1App {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int result = 0;

        System.out.println("Εισάγετε δύο ακεραίους");
        num1 = scan.nextInt();
        num2 = scan.nextInt();

        result = num1 / num2;

        System.out.println("Το αποτέλεσμα είναι: " + result);

    }
}
