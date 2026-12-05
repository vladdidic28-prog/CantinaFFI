package lab3;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import lab4.RegulaPerecheCeai;

/**
 * Etapa 7: o zi la stand (scenariu fix in cod).
 * Rezultatul zilei se reconstituie din bonurile afisate in aceeasi executie.
 */
public class ZiLaStand {

    private final StandFrunza stand = new StandFrunza();
    private final List<Bon> bonuri = new ArrayList<>();

    public ZiLaStand() {
        CombouriFrunza.adauga(stand);
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        new ZiLaStand().ruleaza();
    }

    public void ruleaza() {
        System.out.println("=== O zi la " + Parametri.DENUMIRE_STAND + " ===");
        System.out.println("N = " + Parametri.N + " | produse minime = " + Parametri.MIN_PRODUSE
                + " | reducere combo = " + Parametri.REDUCERE_COMBO + "% | cadou la fiecare al "
                + Parametri.K_CADOU + "-lea bon");

        // Comanda 1: regula proprie ACTIVA (bautura calda + patiserie)
        Comanda c1 = new Comanda();
        c1.adauga(stand.get("sencha"), 2);
        c1.adauga(stand.get("scone"), 1);
        proceseaza("Comanda 1 (regula 'Perechea de ceai' activa)", c1);

        // Comanda 2: regula NU se activeaza (bautura rece)
        Comanda c2 = new Comanda();
        c2.adauga(stand.get("limonada"), 2);
        c2.adauga(stand.get("placinta"), 1);
        proceseaza("Comanda 2 (regula inactiva)", c2);

        // Comanda 3: meniu combo + o bautura rece
        Comanda c3 = new Comanda();
        c3.adauga(stand.get("combo-ceai-placinta"), 1);
        c3.adauga(stand.get("icetea"), 1);
        proceseaza("Comanda 3 (meniu combo)", c3);

        // Comanda 4: refuzata PARTIAL din cauza stocului (sandvisuri: cerut 5, disponibil 3)
        Comanda c4 = new Comanda();
        c4.adauga(stand.get("sandvis"), 5);
        c4.adauga(stand.get("earlgrey"), 1);
        c4.adauga(stand.get("limonada"), 1);
        proceseaza("Comanda 4 (refuzata partial: stoc insuficient)", c4);

        // Comanda 5: ultimele 3 sandvisuri
        Comanda c5 = new Comanda();
        c5.adauga(stand.get("sandvis"), 3);
        proceseaza("Comanda 5", c5);

        // Comanda 6: bonul nr. k => cadou; regula proprie activa
        Comanda c6 = new Comanda();
        c6.adauga(stand.get("matcha"), 1);
        c6.adauga(stand.get("placinta"), 1);
        proceseaza("Comanda 6 (bonul nr. k, cu cadou)", c6);

        // Comanda 7: combo refuzat (sandvisul s-a terminat) + trei ice tea
        Comanda c7 = new Comanda();
        c7.adauga(stand.get("combo-sandvis-ceai"), 1);
        c7.adauga(stand.get("icetea"), 3);
        proceseaza("Comanda 7 (combo refuzat: componenta epuizata)", c7);

        inchideZiua();
    }

    private void proceseaza(String titlu, Comanda comanda) {
        System.out.println("\n>>> " + titlu);
        if (comanda.esteGoala()) {
            System.out.println("  Comanda goala: nu se emite bon.");
            return;
        }
        Bon bon = new Bon(comanda, new RegulaPerecheCeai());
        bonuri.add(bon);
        bon.afiseaza();
    }

    private void inchideZiua() {
        System.out.println("\n========== INCHIDEREA ZILEI ==========");

        BigDecimal incasari = BigDecimal.ZERO;
        Map<String, Integer> vandute = new LinkedHashMap<>();
        for (Bon bon : bonuri) {
            incasari = incasari.add(bon.total());
            for (LinieComanda l : bon.getComanda().getLinii()) {
                vandute.merge(l.getProdus().getDenumire(), l.getCantitate(), Integer::sum);
            }
        }

        System.out.println("Numar de bonuri emise: " + bonuri.size());
        StringBuilder detaliu = new StringBuilder();
        for (Bon bon : bonuri) {
            if (detaliu.length() > 0) {
                detaliu.append(" + ");
            }
            detaliu.append(bon.total());
        }
        System.out.println("Incasari totale: " + incasari + " lei  (" + detaliu + ")");

        String celMaiVandut = null;
        int max = 0;
        for (Map.Entry<String, Integer> e : vandute.entrySet()) {
            if (e.getValue() > max) {
                max = e.getValue();
                celMaiVandut = e.getKey();
            }
        }
        System.out.println("Produsul cel mai vandut: " + celMaiVandut + " (" + max + " buc.)");

        System.out.println("\nStoc ramas:");
        for (Produs p : stand.produse()) {
            System.out.printf("  %-26s %3d%n", p.getDenumire(), p.getStoc());
        }
        System.out.println("Combo-uri (stoc derivat din componente):");
        for (MeniuCombo c : CombouriFrunza.lista(stand)) {
            System.out.printf("  %-26s %3d%n", c.getDenumire(), c.getStoc());
        }
    }
}
