package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Επαναληπτικά ο χρήστης προσπαθεί να μαντέψει
 * τον μυστικό ακέραιο
 */
public class SecretIterative {

    public static void main(String[] args) {
        final int SECRET = 15;
        Scanner scan = new Scanner(System.in);
        int guess = 0;

        while (true) {
            System.out.println("Guess a number (int):");
            guess = scan.nextInt();

            if (guess != SECRET) {
                System.out.println("Λάθος επιλογή Προσπάθησε ξανά.");
                continue;
            }

            System.out.println("Συγχαρητήρια! Μαντέψατε σωστά");
            break;
        }






//        while (true) {
//            System.out.println(" Πρσπαθήστε να μαντέψετε τον μυστικό αριθμό");
//            guess = scan.nextInt();
//
//            if (guess == SECRET) {
//                System.out.println("Συγχαρητήρια μαντέψατε το σωστό αριθμό");
//                break;
//            }
//
//                System.out.println("Λάθος επιλογή προσπαθήστε ξανα");
//        }
    }
}