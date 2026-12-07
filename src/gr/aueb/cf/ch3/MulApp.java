package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει έναν ακέραιο έστω n
 * και το πρόγραμμα υπολογίζει το γινόμενο
 * 1 * 2 ... * n
 */

public class MulApp {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int num = 0;
        int mul = 1;
        int i = 1;

        System.out.println("Παρακαλώ εισάγετε αριθμό");
        num = scan.nextInt();

        while (i <= num) {
            mul *= i;
            i++;
        }

        System.out.printf("Το γινόμενο είναι: %,d%n", mul);

    }
}
