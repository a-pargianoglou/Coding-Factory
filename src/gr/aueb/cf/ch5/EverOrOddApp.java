package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * Ορίζει τις μεθόδους isEven και isOdd για τον
 * έλεγο ενός ακεραίου αν είναι άρτιος ή περιττος.
 */
public class EverOrOddApp {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num1 = 0;
        boolean isEven = false;

        System.out.println("Παρακαλώ εισάγετε αριθμό");
        num1 = scan.nextInt();

        isEven = isEven(num1);

        System.out.println(isEven);



    }

    /**
     *
     * @param a   the int to evaluate.
     * @return true if a is even false otherwise.
     */
    public static boolean isEven(int a) {
        return a % 2 == 0;
    }

    public static boolean isOdd(int a ) {
        return !isEven(a);

    }


}
