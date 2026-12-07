package gr.aueb.cf.ch2;
/*
* Ο χρήστης δίνει ένα ακέραιο ποσό σε ευρώ και
* το πρόγραμμα το μετατρέπει σε δολάρια ΗΠΑ
* με βάση μια ισοτιμία: Έστω 1 ευρώ = 99 USA cents.
*
* Αν για παράδειγμα ο χρήστης δώσει 100 ευρώ  τότε
* τα συνολικά USA cents είναι 99 * 100 = 9900 και
* αυτο αντιστοιχεί σε 99 USA DOLLARS ΚΑΙ 0 USA cents.
 */

import java.util.Scanner;

public class EuroToUsdConverter {

    public static void main(String[] args) {

        //Δήλωση και αρχικοποίηση μεταγραφών
       final int PARITY = 99;
       final int CENTS_PER_DOLLAR = 100;
       
        Scanner scan = new Scanner(System.in);
        int inputEuros = 0;
        int totalUsaCents = 0;
        int usaDollars = 0;
        int usaCents = 0;
        
        // Data Input
        System.out.println("Εισάγετε ποσό σε ευρώ");
        inputEuros = scan.nextInt();
        
        //Data Processing
        totalUsaCents = inputEuros * PARITY;
        usaDollars = totalUsaCents / CENTS_PER_DOLLAR;
        usaCents = totalUsaCents % CENTS_PER_DOLLAR;
        
        //Εκτύπωση Αποτελεσμάτων
        System.out.printf("%d Ευρώ = %d USA δολάρια και %d USA cents%n", inputEuros, usaDollars, usaCents);

    }
}
