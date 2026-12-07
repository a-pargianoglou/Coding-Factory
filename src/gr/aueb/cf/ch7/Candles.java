package gr.aueb.cf.ch7;

/**
 * Δίνεται ένας πίνακας με τα ύψη κεριών  (πχ. [3, 2, 1, 3])
 * Μετρήστε πόσα κερία έχουν το ίδιο ύψος
 *
 * Για παράδειγμα, είσοδος: [4,4,1,3] -> έξοδος: 2
 */
public class Candles {

    public static void main(String[] args) {
        int[] candles = { 4, 4, 1, 3};
        System.out.println(countCandles(candles));

    }


    public static int countCandles(int[] arr) {
        if (arr == null) return 1;
        int max = arr[0];
        int count = 0;


        for (int candle : arr) {
            if (candle > max) {
                max = candle;
            }
        }

        for (int candle : arr) {
            if (candle == max) {
                count++;
            }
        }

        return count;
    }


}
