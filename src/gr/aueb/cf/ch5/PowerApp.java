package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * Υπολογίζει τη δύναμη του α^b με μέθοδο
 */
public class PowerApp {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = 0;
        int b = 0;
        int result = 0;

        System.out.println("Παρακαλώ εισάγετε 2 ακέραιους");
        a = scan.nextInt();
        b = scan.nextInt();

        result = power(a, b);

        System.out.printf("%d^%d = %d%n", a, b, result);

    }

    /**
     * Calculates the power of a^b
     * @param a the base.
     * @param b the exponent.
     * @return the power a^b
     */

    public static int power(int a, int b) {
        int result = 1;

        for (int i = 1; i <= b; i++) {
            result *= a;
        }
        return result;
    }
}
