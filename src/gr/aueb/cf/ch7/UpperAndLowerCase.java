package gr.aueb.cf.ch7;

/**
 * Δοθέντος ενός String μετατρέπει σε κεφαλαία-πεζά εναλλάξ.
 * Παράδειγμα: "Coding Factory" -> "CoDiNg FaCtOrY"
 * έχουμε έναν counter στον πίνακα. αν ο counter είναι μονός τότε κεφαλαίο, αν είναι περιττός μικρό
 *
 * Character wrapper class ->
 * Character.isLetter(ch)
 * Character.
 * Character
 *
 */


public class UpperAndLowerCase {

    public static void main(String[] args) {
        String inputStr = "Coding Factory";
        String result = upperLower(inputStr);
        System.out.println(result);

    }

    public static String upperLower(String inputStr) {
       char ch;
       int letterIndex = 0;
       StringBuilder sb = new StringBuilder();

        for (int i = 0; i < inputStr.length(); i++) {
            ch = inputStr.charAt(i);
            if (Character.isLetter(ch)) {
                ch = (letterIndex % 2 == 0)
                ? Character.toUpperCase(ch)
                : Character.toLowerCase(ch);
                letterIndex++;
            }
            sb.append(ch);
        }
        return sb.toString();

    }

    }

