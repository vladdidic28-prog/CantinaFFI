package lab3;

import java.util.List;
import java.util.Locale;

/** Etapa 3: ierarhia de clase a standului, cu pretul de baza si pretul final. */
public class Etapa3Demo {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        StandFrunza stand = new StandFrunza();
        List<Produs> produse = stand.produse();

        System.out.println("=== Etapa 3: produsele standului " + Parametri.DENUMIRE_STAND + " ===");
        System.out.println("N = " + Parametri.N + ", minim produse = " + Parametri.MIN_PRODUSE
                + ", produse in catalog = " + produse.size());
        System.out.println();
        for (Produs p : produse) {
            System.out.println(p);
        }

        System.out.println("\n--- De unde vine diferenta intre pretul de baza si cel final ---");
        for (Produs p : produse) {
            System.out.printf("%-26s %-14s baza %6.2f -> final %6.2f (diferenta %+.2f)%n",
                    p.getDenumire(), p.getClass().getSimpleName(), p.getPret(), p.pretFinal(),
                    p.pretFinal() - p.getPret());
        }

        System.out.println("\n--- Ierarhia (doua niveluri sub Produs) ---");
        Produs sencha = stand.get("sencha");
        System.out.println(sencha.getClass().getSimpleName() + " extinde "
                + sencha.getClass().getSuperclass().getSimpleName() + " extinde "
                + sencha.getClass().getSuperclass().getSuperclass().getSimpleName());
    }
}
