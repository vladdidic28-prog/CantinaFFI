package lab4;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import lab3.BauturaRece;
import lab3.Bon;
import lab3.Comanda;
import lab3.CombouriFrunza;
import lab3.LinieComanda;
import lab3.Parametri;
import lab3.Produs;
import lab3.StandFrunza;

/**
 * Lucrarea nr. 4, Etapa 6: o zi la stand, a doua versiune.
 * Foloseste Catalog (afisare, top, valoarea stocului), interfetele Perisabil si
 * PreparatLaComanda si regulile de reducere. ZiLaStand decide ce reguli sunt valabile
 * pentru fiecare comanda (regulile zilei + happy hour intre 15:00 si 17:00);
 * bonul aplica dintre ele regula cea mai avantajoasa pentru client.
 * Raportul zilei se reconstituie din bonurile afisate in aceeasi executie.
 */
public class ZiLaStand {

    private final StandFrunza stand = new StandFrunza();
    private final Catalog catalog = new Catalog(Parametri.DENUMIRE_STAND);
    private final List<Bon> bonuri = new ArrayList<>();

    /** Regulile valabile toata ziua. */
    private final RegulaReducere[] reguliZi = {
            new ReducereProcentFix(ParametriLab4.PROCENT_FIX),
            new ReducerePestePrag(ParametriLab4.PRAG_COMANDA, ParametriLab4.REDUCERE_PESTE_PRAG),
            new RegulaPerecheCeai()
    };

    /** Regula de happy hour, transmisa ca expresie lambda: -20% din valoarea bauturilor reci. */
    private final RegulaReducere happyHour = RegulaReducere.numita("Happy hour -20% bauturi reci", c -> {
        BigDecimal reci = BigDecimal.ZERO;
        for (LinieComanda l : c.getLinii()) {
            if (BauturaRece.CATEGORIE.equals(l.getProdus().categorie())) {
                reci = reci.add(l.subtotal());
            }
        }
        return reci.multiply(new BigDecimal("0.20")).setScale(2, RoundingMode.HALF_UP);
    });

    public ZiLaStand() {
        CombouriFrunza.adauga(stand);
        catalog.adaugaToate(stand.produse());
        catalog.adaugaToate(CombouriFrunza.lista(stand));
        CeaiVrac senchaVrac = new CeaiVrac("Sencha vrac", 30.0, 10, 50);
        stand.inregistreaza("sencha-vrac", senchaVrac);
        catalog.adauga(senchaVrac);
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        new ZiLaStand().ruleaza();
    }

    public void ruleaza() {
        System.out.println("=== O zi la " + Parametri.DENUMIRE_STAND + " (versiunea 2) ===");
        System.out.println("N = " + Parametri.N + " | procent fix = " + ParametriLab4.PROCENT_FIX
                + "% | prag = " + ParametriLab4.PRAG_COMANDA + " lei (-" + ParametriLab4.REDUCERE_PESTE_PRAG
                + " lei) | top " + ParametriLab4.TOP_K + " | cadou la fiecare al " + Parametri.K_CADOU + "-lea bon");
        System.out.println("\nCatalogul la deschidere:");
        catalog.afiseaza();
        System.out.println("Valoarea stocului la deschidere: " + catalog.valoareStoc() + " lei");

        titlu("Comanda 1, ora 10:00");
        Comanda c1 = new Comanda();
        c1.adauga(stand.get("sencha"), 2);
        c1.adauga(stand.get("scone"), 1);
        emiteBon(c1, false);

        titlu("Comanda 2, ora 11:30");
        Comanda c2 = new Comanda();
        c2.adauga(stand.get("limonada"), 3);
        c2.adauga(stand.get("placinta"), 1);
        c2.adauga(stand.get("icetea"), 2);
        emiteBon(c2, false);

        titlu("Comanda 3, ora 12:15");
        Comanda c3 = new Comanda();
        c3.adauga(stand.get("combo-ceai-placinta"), 1);
        c3.adauga(stand.get("sencha-vrac"), 1);
        c3.adauga(stand.get("earlgrey"), 1);
        emiteBon(c3, false);

        titlu("Comanda 4, ora 13:00");
        Comanda c4 = new Comanda();
        c4.adauga(stand.get("sandvis"), 2);
        c4.adauga(stand.get("matcha"), 1);
        c4.adauga(stand.get("fructe"), 1);
        emiteBon(c4, false);

        titlu("Comanda 5, ora 15:30 (happy hour)");
        Comanda c5 = new Comanda();
        c5.adauga(stand.get("icetea"), 4);
        c5.adauga(stand.get("limonada"), 2);
        emiteBon(c5, true);

        titlu("Comanda 6, ora 16:00 (happy hour)");
        Comanda c6 = new Comanda();
        c6.adauga(stand.get("limonada"), 1);
        c6.adauga(stand.get("placinta"), 1);
        c6.adauga(stand.get("earlgrey"), 1);
        emiteBon(c6, true);

        titlu("Comanda 7, ora 17:30");
        Comanda c7 = new Comanda();
        c7.adauga(stand.get("combo-matcha-scone"), 3);
        c7.adauga(stand.get("sencha"), 2);
        emiteBon(c7, false);

        titlu("Comanda 8, ora 18:00 (sandvis refuzat: stoc insuficient)");
        Comanda c8 = new Comanda();
        c8.adauga(stand.get("sandvis"), 2);
        c8.adauga(stand.get("scone"), 1);
        emiteBon(c8, false);

        inchideZiua();
    }

    private static void titlu(String text) {
        System.out.println("\n>>> " + text);
    }

    private void emiteBon(Comanda comanda, boolean esteHappyHour) {
        if (comanda.esteGoala()) {
            System.out.println("  Comanda goala: nu se emite bon.");
            return;
        }
        RegulaReducere[] reguli = reguliZi;
        if (esteHappyHour) {
            reguli = Arrays.copyOf(reguliZi, reguliZi.length + 1);
            reguli[reguliZi.length] = happyHour;
        }
        Bon bon = new Bon(comanda, reguli);
        bonuri.add(bon);
        bon.afiseaza();

        // Interfata PreparatLaComanda: timpul de asteptare = cel mai lung timp de preparare din comanda
        int asteptare = 0;
        for (LinieComanda l : comanda.getLinii()) {
            if (l.getProdus() instanceof PreparatLaComanda prep) {
                asteptare = Math.max(asteptare, prep.minutePreparare());
            }
        }
        System.out.println(asteptare > 0 ? "Comanda este gata in aproximativ " + asteptare + " min."
                : "Comanda se serveste imediat.");
    }

    private void inchideZiua() {
        System.out.println("\n========== INCHIDEREA ZILEI ==========");

        BigDecimal incasari = BigDecimal.ZERO;
        StringBuilder detaliu = new StringBuilder();
        Map<String, BigDecimal> reduceriPeRegula = new LinkedHashMap<>();
        Map<String, Integer> bonuriPeRegula = new LinkedHashMap<>();
        BigDecimal totalReduceri = BigDecimal.ZERO;
        for (Bon bon : bonuri) {
            incasari = incasari.add(bon.total());
            detaliu.append(detaliu.length() == 0 ? "" : " + ").append(bon.total());
            if (bon.getRegulaAplicata() != null) {
                String regula = bon.getRegulaAplicata().denumire();
                reduceriPeRegula.merge(regula, bon.getReducere(), BigDecimal::add);
                bonuriPeRegula.merge(regula, 1, Integer::sum);
                totalReduceri = totalReduceri.add(bon.getReducere());
            }
        }

        System.out.println("Numar de bonuri emise: " + bonuri.size());
        System.out.println("Incasari totale: " + incasari + " lei  (" + detaliu + ")");

        System.out.println("\nReducerile acordate, pe reguli:");
        for (Map.Entry<String, BigDecimal> e : reduceriPeRegula.entrySet()) {
            int n = bonuriPeRegula.get(e.getKey());
            System.out.printf("  %-32s %2d %-6s %8s lei%n", e.getKey(), n, n == 1 ? "bon" : "bonuri", e.getValue());
        }
        System.out.printf("  %-32s %9s %8s lei%n", "TOTAL reduceri", "", totalReduceri);

        int k = ParametriLab4.TOP_K;
        System.out.println("\nTopul produselor dupa vanzari (top " + k + "):");
        int loc = 1;
        for (Produs p : catalog.top(k, Comparatori.DUPA_VANZARI)) {
            System.out.printf("  %d. %-26s %2d buc.%n", loc++, p.getDenumire(), p.getVandute());
        }

        System.out.println("\nStocul ramas (ordonat alfabetic):");
        for (Produs p : catalog.ordonat()) {
            System.out.printf("  %-26s %3d%s%n", p.getDenumire(), p.getStoc(),
                    p.areStocPropriu() ? "" : "  (derivat din componente)");
        }
        System.out.println("Valoarea stocului ramas: " + catalog.valoareStoc() + " lei");

        // Interfata Perisabil: ce ramane pe raft si nu se mai poate vinde maine
        System.out.println("\nProduse perisabile ramase, de casat la inchidere (termen <= 24 h):");
        for (Produs p : catalog.getProduse()) {
            if (p instanceof Perisabil per && per.seVindeInAceeasiZi() && p.getStoc() > 0) {
                System.out.printf("  %-26s %3d buc. (%s)%n", p.getDenumire(), p.getStoc(), per.eticheta());
            }
        }
    }
}
