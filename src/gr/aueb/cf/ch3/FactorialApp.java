package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 *  Υπολογίζει το παραγοντικό του n! = 1 * 2 * 3 .. *n
 *  όπου το n είναι ακέραιος και το εισάγει ο χρήστης.
 *
 *  π.χ 3! = 1 * 2 * 3 = 6
 */

public class FactorialApp {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int num = 0;
        int i = 1;
        int result = 1;

        System.out.println(" Παρακαλώ εισάγετε αριθμό n!");
        num = scan.nextInt();

        while (i <= num) {
            result *= i;       // result = result * i
            i++;
        }

        System.out.printf("Το παραγοντικό του %d! είναι %d%n", num, result);


    }
}
