package gr.aueb.cf.ch8;

import java.util.Scanner;

/**
 * Η {@link BankApp} παρέχει μόνο μια υπξηρεσία
 * την υπηρεσία κατάθεσης.
 */
public class BankApp {
    static double balance = 0.0;

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        double amount = 0.0;

        try {
            System.out.println("Εισάγετε το ποσό κατάθεσης");
            amount = scan.nextDouble();

            deposit(amount);

            System.out.println("Η κατάθεση ολοκληρόθηκε. Το νέο υπόλοιπο είναι: " + balance);
        } catch (Exception e) {
            System.out.println("Η κατάθεση απέτυχε");

        }
    }


        /**
         * Καταθέτει ένα ποσό στο υπόλοιπο του λογαριασμού
         * @param amount  Το ποσό που καταθέτει. Πρέπει να είναι θετικός αριθμός
         * @throws Exception  Αν το ποσό είναι αρνητικό, δημιουργείται μια εξαίρεση
         */
        public static void deposit( double amount) throws Exception { //Checked exceptions
            try {
                if (amount < 0) throw new Exception("Το ποσό δε μπορεί να είναι αρνητικό");  //Custom Exception
                balance += amount;
            } catch (Exception e) {
                System.err.println("Σφάλμα: " + e.getMessage());   //logging
                throw e;                                    //rethrow
            }

        }

}
