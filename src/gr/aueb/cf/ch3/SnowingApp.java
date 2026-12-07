package gr.aueb.cf.ch3;

/*
* Ο χρήστης εισάγει αν βρέχει
* και τη θερμοκρασια και το
* πρόγραμμα αποφασίζει αν
* χιονίζει. Χιονίζει σημαίνει ότι
* βρέχει ΚΑΙ η θερμοκρασία είναι < 0
 */

import java.util.Scanner;

public class SnowingApp {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        boolean isItRaining = false;
        int temperature = 0;
        boolean isItSnowing = false;

        System.out.print("Εισάγετε αν βρέχει (true/false)");
        isItRaining = scan.nextBoolean();

        System.out.print("Εισάγετε τη θερμοκρασία");
        temperature = scan.nextInt();

        isItSnowing = isItRaining && (temperature < 0);

        System.out.println("Χιονίζει: " + isItSnowing);
    }
}
