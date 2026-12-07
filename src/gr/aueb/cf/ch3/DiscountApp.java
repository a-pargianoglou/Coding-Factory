package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει την τιμή ενός προιόντος και
 * το ποσοστό έκπτωσης και το πρόγραμμα
 * υπολογίζει την τελική τιμή
 *
 * Rules:
 *   Price >= 0 -> Έξοδος
 *   discount >= 0 && discount <= 100
 */

public class DiscountApp {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int price = 0;
        int discount = 0;
        int totalPrice = 0;

        while (true) {
            System.out.println("Παρακαλώ εισάγετε την τιμή του προιόντος (Έξοδος με 0)");
            price = scan.nextInt();

            if (price ==0) {
                System.out.println("Εξοδος από το πρόγραμμα");
                break;
            }

            if (price < 0) {
                System.out.println("Η τιμή δε μπορεί να γίνει αρνητική");
                continue;
            }

            System.out.println("Παρακαλώ εισάγετε ποσοστό έκπτωσης (0 - 100)");
            discount = scan.nextInt();

            if (discount < 0 || discount > 100) {
                System.out.println("Η έκπτωση πρέπει να είναι μεταξυ 0 και 100");
                continue;
            }

            totalPrice = price * (100 - discount) / 100;

            System.out.printf("Η τιμή %d με ποσοστό έκπτωσης %d είναι %d%n", price, discount, totalPrice);
        }
    }
}
