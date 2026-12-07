package gr.aueb.cf.ch5;


import java.util.Scanner;

/**
 * Ο  χρήστης εισάγει τις τρείς πλευρές του τριγώνου και
 * το πρόγραμμα αποφασίζει αν το τρίγωνο είναι ορθογώνιο
 */

public class RightTriangleApp {

    public static void main(String[] args) {
        final double EPSILON = 0.000005;
        Scanner scan = new Scanner(System.in);
        double a = 0;
        double b = 0;
        double c = 0;
        boolean isRight = false;

        System.out.println("Εισάγετε τις τρείς πλευρές του τριγώνου (ξεκινόντας απο την υποτίνουσα)");
        a = scan.nextDouble();
        b = scan.nextDouble();
        c = scan.nextDouble();

        isRight = Math.abs(a * a - b * b - c * c) < EPSILON;

        System.out.println("Το τρίγωνο είναι ορθογώνιο:" + isRight);
    }
}
