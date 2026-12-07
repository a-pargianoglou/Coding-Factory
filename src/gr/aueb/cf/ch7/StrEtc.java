package gr.aueb.cf.ch7;

/**
 * Διάφορες λειτουργίες με Strings
 */
public class StrEtc {

    public static void main(String[] args) {

        // Split a string into an array of strings
        String s = "Athens Uni of Eco and Business";
        String[] lexemes;

        lexemes = s.split(" ");   //delimiter είναι το κενό

        for (String lexeme : lexemes) {
            System.out.println(lexeme + " ");
        }

        // Concatenate strings
        String s1 = "Coding";
        String s2 = "Factory";
        String s3 = s1 + s2;
        String s4 = s1.concat(s2);
        String s5 = s1.concat("").concat(s2);  // Chaining


        // Replace
        String s6 = s.replace(" ", "_");
        String s7 = s6.replaceAll(" +", "_");


        // Format
        char row = 'A';
        int col = 12;

        String seat = String.format("%c%d", row, col);
        System.out.println(seat);


        // Trim
        String s8 = "     Coding Factory   ";
        String s9 = s8.trim();



        // To Upper/Lower Case
        String s10 = "Coding Factory";
        String s11 = "coding factory";

        // Normalize
        boolean areEqualIgnoringCase = s10.toUpperCase().equals(s11.toUpperCase());       //equalsIgnoreCase





    }
}
