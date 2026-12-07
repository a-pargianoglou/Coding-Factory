package gr.aueb.cf.ch7;

/**
 * Διάσχιση (traverse) ενός String και reverse
 * με τη χρήση της charAt().
 */
public class StrTraverse {

    public static void main(String[] args) {
        String s = "Coding Factory";

        for (int i = 0; i < s.length(); i++) {
            System.out.println(s.charAt(i) + " ");
        }
        System.out.println();


        for (int i = s.length() - 1; i > 0; i--) {
            System.out.println(s.charAt(i) + " ");
        }


        //String Traverse με την substring()

        for (int i = 0; i < s.length(); i++) {
            System.out.println(s.substring(i, i + 1) + " ");
        }





    }
}
