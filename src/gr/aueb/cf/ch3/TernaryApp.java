package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Τριαδικός τελεστής για τον υπολογισμό του μικρότερου μεταξύ
 * δυο ακεραίων
 */

public class TernaryApp {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int min = 0;

        // Data Input
        System.out.println("Παρακαλώ εισάγετε δύο ακεραίους");
        num1 = scan.nextInt();
        num2 = scan.nextInt();

        // Process Data

//        // Conditional assignment
//        if (num1 < num2) {
//            min = num1;
//        } else {
//            min = num2;
//        }

        min = (num1 < num2) ? num1 : num2;

        System.out.printf(" Ο μικρότερος μεταξύ %d και %d είναι ο %d%n", num1, num2, min);
    }
}
