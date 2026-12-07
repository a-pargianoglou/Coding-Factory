package gr.aueb.cf.ch4;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει το base
 * και το power και το πρόγραμμα
 * υπολογίζει και εκτυπώνει το base^power
 *
 * Για παράδειγμα 2^10 = 1024
 */
public class PowerApp {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int base = 0;
        int power = 0;
        int sum = 1;

        System.out.println("Παρακαλώ εισάγετε αριθμό base και αριθμό power");
        base = scan.nextInt();
        power = scan.nextInt();

        for (int i = 1; i <= power; i++){
            sum *= base;
        }

        System.out.printf("Το %d με δύναμη %d είναι ίσο με %d%n", base, power, sum);
    }
}
