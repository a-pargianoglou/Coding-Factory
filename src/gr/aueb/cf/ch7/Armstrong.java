package gr.aueb.cf.ch7;

/**
 * Ένας Armstrong αριθμός είναι ένας αριθμός που ισούται με το άθροισμα των ψηφίων του,
 * καθένα απο τα οποία υψώνεται στη δύναμη του αριθμού των ψηφίων.
 *
 * Για παράδειγμα, αν ο αριθμός 153 είναι ένας Armstrong αριθμός επειδή:
 * 1^3 + 5^3 + 3^3 = 153
 */
public class Armstrong {

    public static void main(String[] args) {
        int num = 153;
        System.out.println( num + "is Armstrong: " + isArmstrong(num));


    }


    public static boolean isArmstrong(int num) {
        int numberOfDigits = 0;
        int temp = 0;
        int digit = 0;
        int sum = 0;

        temp = num;
        while (true) {
            numberOfDigits++;
            temp /= 10;  // temp = temp / 10;
            if (temp == 0) {
                break;
            }
        }

        temp = num;
        while (true) {
            digit = temp % 10;  // Get last digit
            sum += (int) Math.pow(digit, numberOfDigits); // Add the digit raised to the power
            temp /= 10; // Remove last digit
            if (temp == 0) {
                break;
            }

        }

        return sum == num;
    }

}
