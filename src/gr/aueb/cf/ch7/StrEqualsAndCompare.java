package gr.aueb.cf.ch7;

/**
 * String equals and compare operations
 * In Java we use .equals() για ισότητα.
 */
public class StrEqualsAndCompare {

    public static void main(String[] args) {
        String s1 = "Coding Factory";
        String s2 = "Coding Factory";

        System.out.println(s1 == s2);    //Ισότητα δεικτών
        System.out.println(s1.equals(s2)); // Ισότητα περιεχομένου


        String s3 = new String("Coding Factory");
        System.out.println(s1 == s3);    // False
        System.out.println(s1.equals(s3));  //True

        System.out.println(s1.equalsIgnoreCase(s2));    //true, αγνοεί τα cases

        // compareTo() method
        if (s1.compareTo(s2) > 0) {
            System.out.println("s1 > s2");
        } else if (s1.compareTo(s2) < 0) {
            System.out.println("s1 < s2");
        } else {     //if (s1.compareTo(s2) == 0)
            System.out.println("s1 == s2");
        }
    }
}
