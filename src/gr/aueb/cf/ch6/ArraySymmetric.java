package gr.aueb.cf.ch6;

/**
 * Ένας πίνακας είναι συμμετρικός αν διαβάζεται το ίδιο απο αριστερα προς δεξια
 * και δεξθά προς τα αριστερά
 * Π.χ ο πίνακας [1,2,3,2,1] είναι συμμετρικός.
 */
public class ArraySymmetric {

    public static void main(String[] args) {
        int[] arr = {1,2,3,2,1};
        int[] arr2 = {1, 2, 3, 4 ,5};
        int[] arr3 = {1 ,2 ,3 ,4, 3, 2, 1};

        System.out.println(isArraySymmetric(arr));
        System.out.println(isArraySymmetric(arr2));
        System.out.println(isArraySymmetric(arr3));


    }


    /**
     * Ελέγχει αν ένας πίνακας είναι συμμετρικος
     * @param arr ο πίνακας που διαβάζει
     * @return true ή false στη συμμετρικότητα
     */
    public static boolean isArraySymmetric(int[] arr){
        if (arr == null) return false;

        for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
            if (arr[i] != arr[j]) {
                return false;
            }
        }

        return true;

    }
}
