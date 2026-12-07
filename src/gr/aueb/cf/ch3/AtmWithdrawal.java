package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης να εισάγει ένα ποσό για ανάληψη (πολλαπλάσιο του 20)
 * και το πρόγραμμα να αφαιρεί το ποσό απο το υπόλοιπο του λογαριασμού
 * ελέγχοντας 1) όταν το ποσό 0, έξοδος 2) να μήν επιτρέπει όταν το ποσό
 * είναι αρνητικό να μη γίνεται ανάληψη αρνητικού 3) όταν το ποσό δέν είναι
 * πολλαπλάσιο του 20 δεν επιτρέπεται ανάληψη
 */
public class AtmWithdrawal {

    public static void main(String[] args) {
        final int EURO = 20;
        Scanner scan = new Scanner(System.in);
        int balance = 500;
        int amount = 0;

        while (true) {
            System.out.println("Παρακαλώ εισάγετε ποσό για ανάληψη (Πολλαπλάσιο του 20). 0 για έξοδο");
            amount = scan.nextInt();

            if (amount == 0)  {
                System.out.println("Έξοδος...");
                break;

            }

            if (amount < 0 ) {
                System.out.println("Το ποσό δε μπορεί να είναι αρνητικό");
                continue;
            }

            if (amount % EURO != 0) {
                System.out.println("Το ποσό πρέπει να είναι πολλαπλάσιο του 20");
                continue;
            }

            if (amount > balance) {
                System.out.println("Ανεπαρκές υπόλοιπο");
                continue;
            }

            balance -= amount;

            System.out.printf("Ανάληψη %d ευρώ. Το νέο σας υπόλοιπο είναι %d \u20AC %n", amount, balance);


        }

    }
}
