package lab4;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;

import lab3.BauturaRece;
import lab3.Bon;
import lab3.Comanda;
import lab3.LinieComanda;
import lab3.StandFrunza;

/** Lucrarea nr. 4, Etapa 5: regulile de reducere interschimbabile. */
public class Lab4E5Demo {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        StandFrunza stand = new StandFrunza();

        RegulaReducere procent = new ReducereProcentFix(ParametriLab4.PROCENT_FIX);
        RegulaReducere prag = new ReducerePestePrag(ParametriLab4.PRAG_COMANDA, ParametriLab4.REDUCERE_PESTE_PRAG);
        RegulaReducere pereche = new RegulaPerecheCeai();
        // Regula transmisa ca expresie lambda: -20% din valoarea bauturilor reci
        RegulaReducere happyHour = RegulaReducere.numita("Happy hour -20% bauturi reci", c -> {
            BigDecimal reci = BigDecimal.ZERO;
            for (LinieComanda l : c.getLinii()) {
                if (BauturaRece.CATEGORIE.equals(l.getProdus().categorie())) {
                    reci = reci.add(l.subtotal());
                }
            }
            return reci.multiply(new BigDecimal("0.20")).setScale(2, RoundingMode.HALF_UP);
        });

        System.out.println("=== Lab4 - Etapa 5: regulile de reducere ===");
        System.out.println("Procent fix = 5 + N % 5 = " + ParametriLab4.PROCENT_FIX + "%; prag = 100 + 10 * (N % 4) = "
                + ParametriLab4.PRAG_COMANDA + " lei (reducere " + ParametriLab4.REDUCERE_PESTE_PRAG + " lei)");

        Comanda c = new Comanda();
        c.adauga(stand.get("sencha"), 2);
        c.adauga(stand.get("placinta"), 1);
        c.adauga(stand.get("limonada"), 2);
        c.adauga(stand.get("scone"), 1);

        System.out.println("\n--- Aceeasi comanda, emisa cu cate o singura regula ---");
        for (RegulaReducere r : new RegulaReducere[] {procent, prag, pereche, happyHour}) {
            System.out.println("\nRegula: " + r.denumire());
            new Bon(c, r).afiseaza();
        }

        System.out.println("\n--- Aceeasi comanda, cu toate regulile: bonul alege cea mai avantajoasa ---");
        new Bon(c, procent, prag, pereche, happyHour).afiseaza();

        System.out.println("\n--- Comanda mica: 1 x Matcha Latte + 1 x Placinta cu mere, toate regulile ---");
        Comanda mica = new Comanda();
        mica.adauga(stand.get("matcha"), 1);
        mica.adauga(stand.get("placinta"), 1);
        for (RegulaReducere r : new RegulaReducere[] {procent, prag, pereche, happyHour}) {
            System.out.printf("  %-30s reducere %6s lei%n", r.denumire(), r.reducere(mica));
        }
        new Bon(mica, procent, prag, pereche, happyHour).afiseaza();

        System.out.println("\n--- Regula noua, scrisa pe loc ca lambda: clasa Bon nu se modifica ---");
        RegulaReducere treiBauturi = RegulaReducere.numita("3+ bauturi: -5 lei", com -> {
            int bucati = 0;
            for (LinieComanda l : com.getLinii()) {
                if (l.getProdus().categorie().startsWith("Bauturi")) {
                    bucati += l.getCantitate();
                }
            }
            return bucati >= 3 ? new BigDecimal("5.00") : BigDecimal.ZERO;
        });
        System.out.println("Reducere '" + treiBauturi.denumire() + "' pentru prima comanda: "
                + treiBauturi.reducere(c) + " lei");
        new Bon(c, treiBauturi).afiseaza();
    }
}
