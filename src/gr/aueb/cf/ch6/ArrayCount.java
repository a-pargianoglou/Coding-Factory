package gr.aueb.cf.ch6;

import java.util.Scanner;

/**
 * Μετράει το πλήθος των εμφανίσεων ενός ακεραίου
 * μέσα σε ένα πίνακα
 */
public class ArrayCount {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[] arr = { 1, 2, 2, 4, 4, 5, 6, 7, 8, 9};
        int value = 0;
        int valueTimes = 0;

        System.out.println("Παρακαλώ εισάγετε ακέραιο");
        value = scan.nextInt();

        valueTimes = getCount(arr, value);
        if (value == -1) {
            System.out.println("Η τιμή δεν βρέθηκε");
        } else {
            System.out.printf("Η τιμή %d βρέθηκε %d φορές", value, valueTimes);
        }

    }

    /**
     * Υπολογίζει το πλήθος των εμφανίσεων ενός στοιχείου
     * σε ένα δοσμένο πίνακα
     * @param arr  The input array.
     * @param value  The value to count.
     * @return  the count of occurrences of the value in the array
     *          or -1 if the array is null
     */
    public static int getCount(int[] arr, int value) {
        if (arr == null) return -1;
        int count = 0;

        for (int num : arr) {
            if (num == value) {
                count++;
            }
        }
        return count;

    }
}
