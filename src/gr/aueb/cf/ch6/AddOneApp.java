package gr.aueb.cf.ch6;

/**
 * Έστω οτι αναπαρηστούμε μεγάλους ακέραιους σε μορφή πίνακα.
 * Θέλουμε να προσθέσουμε τη μονάδα.
 */
public class AddOneApp {

    public static void main(String[] args) {
        int[] bigNum= {9, 9, 9, 9 ,9};
        int[] result = addOne(bigNum);

        for (int num : result) {
            System.out.println(num);
        }

    }


    public static int[] addOne(int[] arr) {
        if (arr == null) return null;
        int[] arrOut = new int[arr.length + 1];
        int carry = 1;
        int sum = 0;

        for(int i = arr.length - 1; i >= 0; i--){
            sum = arr[i] + carry;
            arrOut[i + 1] = sum % 10;
            carry = sum / 10;
        }

        if (carry == 1) {
            arrOut[0] = carry;
        }

        return arrOut;
    }
}
