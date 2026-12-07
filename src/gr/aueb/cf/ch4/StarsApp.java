package gr.aueb.cf.ch4;

/**
 * Εκτυπώνει οριζόντια, κάθετα, 1...10,
 * 10...1,  10χ10 αστεράκια.
 */
public class StarsApp {

    public static void main(String[] args) {
        // Δέκα οριζόντια αστεράκια
        for (int i = 1; i <= 10; i++) {
            System.out.print("*");
        }

        // Κάθετα αστεράκια
        for (int i = 1; i <= 10; i++) {
            System.out.println("*");
        }

        // 10 * 10 αστεράκια
        for (int i = 1; i <= 10; i++) {

            for (int j = 1; j <= 10; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        //1η γραμμή 1 αστερακι, 2η 2, 3η 3, .... 10η γραμμή 10 αστεράκια
        for (int i = 1; i <= 10; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        //1η γραμμή 10 αστεράκια, 2η γραμμή 9, ..... 10η γρμαμή 1 αστεράκι
        for (int i = 1; i <= 10; i++) {

            for (int j = 10; j >= i; j--) {
                System.out.print("*");
            }
            System.out.println();


        }

    }
}