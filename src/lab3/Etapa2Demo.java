package lab3;

import java.util.Locale;

/** Etapa 2: verificarea superclasei Produs (id automat, validare, equals, toString). */
public class Etapa2Demo {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        System.out.println("=== Etapa 2: superclasa Produs ===");
        Produs a = new Produs("Espresso", 15.0, 30);
        Produs b = new Produs("Apa plata", 8.0);          // constructorul cu 2 parametri: this(...)
        Produs c = new Produs("Biscuit de ovaz", 12.5, 20);
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println("Id-ul celui de-al treilea produs creat: " + c.getId());

        System.out.println("\n--- Validare: date invalide => IllegalArgumentException ---");
        incearca("new Produs(\"\", 10, 5)", () -> new Produs("", 10, 5));
        incearca("new Produs(\"Cacao\", -3, 5)", () -> new Produs("Cacao", -3, 5));
        incearca("new Produs(\"Cacao\", 3, -1)", () -> new Produs("Cacao", 3, -1));

        Produs d = new Produs("Cacao", 14.0, 10);
        System.out.println("Produsul valid creat dupa 3 esecuri are id = " + d.getId()
                + " (produsele invalide nu consuma id-uri)");

        System.out.println("\n--- equals: dupa denumire, fara diferenta litere mari/mici ---");
        Produs espresso2 = new Produs("ESPRESSO", 99.0, 1);
        System.out.println("a.equals(espresso2) = " + a.equals(espresso2)
                + " (id-uri diferite: " + a.getId() + " si " + espresso2.getId() + ")");
        System.out.println("a.equals(b)         = " + a.equals(b));
        System.out.println("hashCode egal       = " + (a.hashCode() == espresso2.hashCode()));

        System.out.println("\n--- pretFinal() in Produs intoarce pretul de baza ---");
        System.out.printf("%s: baza %.2f, final %.2f%n", a.getDenumire(), a.getPret(), a.pretFinal());
    }

    private static void incearca(String descriere, Runnable actiune) {
        try {
            actiune.run();
            System.out.println(descriere + " -> NU a aruncat exceptie (eroare!)");
        } catch (IllegalArgumentException e) {
            System.out.println(descriere + " -> IllegalArgumentException: " + e.getMessage());
        }
    }
}
