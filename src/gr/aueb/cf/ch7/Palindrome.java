package gr.aueb.cf.ch7;

/**
 * Παλινδρομική (ή καρκινική) λέξη είναι μια λέξη που διαβάζεται
 * το ίδιο και απο τα δύο άκρα π.χ "level", "radar" και "madam"
 */
public class Palindrome {

    public static void main(String[] args) {


    }


    public static boolean isPalindrome(String s) {

        for (int i = 0, j = s.length(); i < j; i++, j--) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
        }
        return true;

    }


    public static boolean isPalindromeV2 (String s) {
        String reversed = new StringBuilder(s).reverse().toString();
        return reversed.equals(s);



//        return new StringBuilder (s)
//                .reverse()
//                .toString()
//                .equals(s);
    }

}
