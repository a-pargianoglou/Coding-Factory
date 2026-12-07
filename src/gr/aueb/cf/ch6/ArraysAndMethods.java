package gr.aueb.cf.ch6;

/**
 * Πώς περνάμε έναν πίνακα ως τυπική παράμετρο σε
 * μια μέθοδο και πώς καλούμε στη συνέχεια μια μέθοδο
 * περνώντας πίνακα ως πραγματική παράμετρο.
 */
public class ArraysAndMethods {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7,};

        printArray(arr);

        printArray(arr, 0, arr.length);

        printArray(arr, 2, 3);
    }




    /**
     * Prints the elements of an array
     * @param arr  the input array to print.
     */
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }

        System.out.println();
    }

    /**
     * Εκτυπώνει ένα slice του πίνακα arr απο low έως high -1
     * Το high είναι exclusive
     * @param arr  the input array to print.
     * @param low  the starting index.
     * @param high the end index (exclusive)
     */
    public static void printArray(int[] arr, int low, int high) {
       if (arr == null) return;
       if (low < 0 || high > arr.length) return;
       if (low > high) return;

       for (int i = low; i < high; i++) {
           System.out.print(arr[i] + " ");
        }

        System.out.println();

    }


}
