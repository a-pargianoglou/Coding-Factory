package gr.aueb.cf.ch3;

/*
* Υπολογίζει το base^power, Ο χρήστης εισάγει
* το base και το power και το πρόγραμμα υπολογίζει
* το base^power και εκτυπώνει το αποτέλεσμα.
 */

import java.util.Scanner;

public class PowerApp {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int base = 0;
        int power = 0;
        int i = 1;
        int result = 1;

        System.out.println("Παρακαλώ εισάγετε ακέραιο βάσης και δύναμης");
        base = scan.nextInt();
        power = scan.nextInt();

        while (i <= power) {
            result *= base;          // result = result * base
            i++;

        }

        System.out.printf("%d^%d = %d%n", base, power, result);
    }
}
