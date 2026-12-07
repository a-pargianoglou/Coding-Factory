package gr.aueb.cf.ch2;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει έναν ακέραιο που αντιστοιχεί σε ώρες και το πρόγραμμα μετατρέπει σε λεπτά και δευτερόλεπτα
 * και τα εκτυπώνει
 */

public class HoursToMinutes {
    public static void main(String[] args) {

        //Data declaration
        Scanner scan = new Scanner(System.in);
        int inputHours = 0;
        int hoursInMinutes = 0;
        int hoursInSeconds = 0;
        final int SEC_PER_HOUR = 3600;
        final int MIN_PER_HOUR = 60;

        //Data input
        System.out.println("Παρακαλώ εισάγετε έναν ακέραιο σε ώρες");
        inputHours = scan.nextInt();

        //Process
        hoursInMinutes = inputHours * MIN_PER_HOUR;
        hoursInSeconds = inputHours * SEC_PER_HOUR;

        //Output
        System.out.printf("Ωρες: %d, Λεπτά: %d, Δευτερόλεπτα: %d\n", inputHours, hoursInMinutes, hoursInSeconds);

    }
}
