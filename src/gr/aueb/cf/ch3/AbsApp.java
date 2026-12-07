package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει έναν ακέραιο, το πρόγραμμα
 * υπολογίζει το απόλυτο του ακεραίου
 * Το απόλυτο ενός ακεραίου είναι πάντα
 * θετικός.
 *
 * Για παράδειγμα το απόλυτο του -5 είναι 5
 * ενώ το απόλυτο του 5 είναι 5.
 */
public class AbsApp {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = 0;
        int abs = 0;

        System.out.println("Παρακαλώ εισάγετε ακέραιο");
        num = scan.nextInt();

        abs = num >= 0 ? num :-num;


//        if (num < 0) {
//            abs = (-1 * num);
//        } else {
//            abs = num;
//        }
        System.out.printf("Το απόλυτο του %d είναι %d%n", num, abs);
    }
}
