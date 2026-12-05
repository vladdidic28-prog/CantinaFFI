package lab3;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;

/** Etapa 4: Comanda (compozitie), stoc, refuz fara eroare, BigDecimal + experimentul din enunt. */
public class Etapa4Demo {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        StandFrunza stand = new StandFrunza();
        Produs sencha = stand.get("sencha");
        Produs limonada = stand.get("limonada");
        Produs sandvis = stand.get("sandvis");

        System.out.println("=== Etapa 4: Comanda (compozitie) ===");

        System.out.println("\n--- Acelasi produs adaugat de doua ori => o singura linie ---");
        System.out.println("Stoc Sencha inainte: " + sencha.getStoc());
        Comanda c1 = new Comanda();
        c1.adauga(sencha, 2);
        c1.adauga(limonada, 1);
        c1.adauga(sencha, 3);
        System.out.println("Numar de linii in comanda: " + c1.getLinii().size() + " (asteptat: 2)");
        for (LinieComanda l : c1.getLinii()) {
            System.out.printf("  %-22s cantitate %d, subtotal %s lei%n",
                    l.getProdus().getDenumire(), l.getCantitate(), l.subtotal());
        }
        System.out.println("Stoc Sencha dupa: " + sencha.getStoc() + " (20 - 2 - 3)");
        System.out.println("Total (BigDecimal, 2 zecimale): " + c1.total() + " lei");

        System.out.println("\n--- Stoc insuficient: refuz cu mesaj, fara exceptie, stoc neschimbat ---");
        System.out.println("Stoc Sandvis inainte: " + sandvis.getStoc());
        Comanda c2 = new Comanda();
        boolean acceptat = c2.adauga(sandvis, 5);
        System.out.println("adauga(Sandvis, 5) a intors: " + acceptat);
        System.out.println("Stoc Sandvis dupa refuz: " + sandvis.getStoc() + " (neschimbat)");
        System.out.println("Comanda goala? " + c2.esteGoala());

        System.out.println("\n--- Experimentul double vs BigDecimal ---");
        double s = 0;
        for (int i = 0; i < 10; i++) {
            s += 0.10;
        }
        System.out.println("double:     " + s);
        BigDecimal b = BigDecimal.ZERO;
        for (int i = 0; i < 10; i++) {
            b = b.add(new BigDecimal("0.10"));
        }
        System.out.println("BigDecimal: " + b);
        System.out.println("new BigDecimal(0.10)   = " + new BigDecimal(0.10));
        System.out.println("new BigDecimal(\"0.10\") = " + new BigDecimal("0.10"));
        System.out.println("Rotunjire: new BigDecimal(\"2.345\").setScale(2, HALF_UP) = "
                + new BigDecimal("2.345").setScale(2, RoundingMode.HALF_UP));
    }
}
