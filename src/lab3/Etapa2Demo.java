package lab3;

import java.util.Locale;

/**
 * Etapa 2: verificarea superclasei Produs (id automat, validare, equals, toString).
 * Lucrarea nr. 4: Produs a devenit abstracta, deci aici se creeaza obiecte ale subclaselor
 * concrete (Gustare, BauturaRece, Patiserie); comportamentul verificat este cel din Produs.
 */
public class Etapa2Demo {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        System.out.println("=== Etapa 2: superclasa Produs ===");
        Produs a = new Gustare("Biscuiti sarati", 15.0, 30, false);
        Produs b = new BauturaRece("Apa plata", 8.0, 0, 250, false);
        Produs c = new Patiserie("Biscuit de ovaz", 12.5, 20, 100, false);
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println("Id-ul celui de-al treilea produs creat: " + c.getId());

        System.out.println("\n--- Validare: date invalide => IllegalArgumentException ---");
        incearca("new Gustare(\"\", 10, 5, false)", () -> new Gustare("", 10, 5, false));
        incearca("new Gustare(\"Covrig\", -3, 5, false)", () -> new Gustare("Covrig", -3, 5, false));
        incearca("new Gustare(\"Covrig\", 3, -1, false)", () -> new Gustare("Covrig", 3, -1, false));

        Produs d = new Gustare("Covrig", 14.0, 10, false);
        System.out.println("Produsul valid creat dupa 3 esecuri are id = " + d.getId()
                + " (produsele invalide nu consuma id-uri)");

        System.out.println("\n--- equals: dupa denumire, fara diferenta litere mari/mici ---");
        Produs espresso2 = new Gustare("BISCUITI SARATI", 99.0, 1, false);
        System.out.println("a.equals(espresso2) = " + a.equals(espresso2)
                + " (id-uri diferite: " + a.getId() + " si " + espresso2.getId() + ")");
        System.out.println("a.equals(b)         = " + a.equals(b));
        System.out.println("hashCode egal       = " + (a.hashCode() == espresso2.hashCode()));

        System.out.println("\n--- pretFinal() este abstracta in Produs; Gustare neincalzita: final = baza ---");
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
