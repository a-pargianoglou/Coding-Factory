package gr.aueb.cf.ch7;

/**
 * s1 α δείξει σε νεα θέση στο heap ενώ το παλιό
 * string μένει χωρίς αναφορά (reference) και θα διαγραφεί
 * από τον garbage collector
 *
 * Επομένως τα strings είναι immutable (αμετάβλητα)
 * Δημηουργείται νέα θέση, τα ίδια δε μεταβάλλονται.
 */
public class StrImmutable {

    public static void main(String[] args) {
        String s1 = "Coding Factory";
        s1 = "Coding Plus";

        System.out.println(s1);
    }
}
