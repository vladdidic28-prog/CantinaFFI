package lab3;

import java.util.Locale;

import lab4.RegulaPerecheCeai;

/**
 * Etapa 5: bonul, cadoul la fiecare al k-lea bon si regula proprie "Perechea de ceai".
 * Lucrarea nr. 4: regula este clasa lab4.RegulaPerecheCeai si se transmite bonului ca parametru.
 */
public class Etapa5Demo {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        StandFrunza stand = new StandFrunza();
        System.out.println("=== Etapa 5: bonul si regula proprie ===");
        System.out.println("k = " + Parametri.K_CADOU + " (fiecare al " + Parametri.K_CADOU
                + "-lea bon primeste cadou)");

        System.out.println("\n--- Scenariul 1: regula SE ACTIVEAZA (bautura calda + patiserie) ---");
        Comanda c1 = new Comanda();
        c1.adauga(stand.get("sencha"), 2);
        c1.adauga(stand.get("scone"), 1);
        new Bon(c1, new RegulaPerecheCeai()).afiseaza();

        System.out.println("\n--- Scenariul 2: regula NU se activeaza (bautura rece + patiserie) ---");
        Comanda c2 = new Comanda();
        c2.adauga(stand.get("limonada"), 2);
        c2.adauga(stand.get("placinta"), 1);
        new Bon(c2, new RegulaPerecheCeai()).afiseaza();

        System.out.println("\n--- Bonurile 3 si 4 (emise fara afisare completa) ---");
        for (int i = 3; i <= 4; i++) {
            Comanda c = new Comanda();
            c.adauga(stand.get("icetea"), 1);
            Bon bon = new Bon(c);
            System.out.println("Bon nr. " + bon.getNumar() + " emis, total " + bon.total()
                    + " lei, cadou: " + (bon.getCadou() != null));
        }

        int k = Parametri.K_CADOU;
        System.out.println("\n--- Bonul " + (k - 1) + " (k - 1): fara cadou ---");
        Bon inainte = null;
        for (int i = 5; i <= k; i++) {
            Comanda c = new Comanda();
            c.adauga(stand.get("fructe"), 1);
            Bon bon = new Bon(c);
            if (bon.getNumar() == k - 1) {
                inainte = bon;
                inainte.afiseaza();
            } else if (bon.getNumar() == k) {
                System.out.println("\n--- Bonul " + k + " (k): CU cadou ---");
                bon.afiseaza();
            }
        }
    }
}
