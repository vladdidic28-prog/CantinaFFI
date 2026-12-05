package lab4;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

import lab3.Bon;
import lab3.Comanda;
import lab3.CombouriFrunza;
import lab3.LinieComanda;
import lab3.Produs;
import lab3.StandFrunza;

/** Lucrarea nr. 4, Etapa 4: ordonarea produselor (Comparable si Comparator) si topul vanzarilor. */
public class Lab4E4Demo {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        StandFrunza stand = new StandFrunza();
        CombouriFrunza.adauga(stand);
        Catalog catalog = new Catalog("Ceainaria Frunza");
        catalog.adaugaToate(stand.produse());
        catalog.adaugaToate(CombouriFrunza.lista(stand));

        System.out.println("=== Lab4 - Etapa 4: ordonarea produselor ===");
        System.out.println("\n--- Bonurile zilei (vanzarile) ---");
        Comanda c1 = new Comanda();
        c1.adauga(stand.get("limonada"), 3);
        c1.adauga(stand.get("placinta"), 1);
        Comanda c2 = new Comanda();
        c2.adauga(stand.get("sencha"), 2);
        c2.adauga(stand.get("limonada"), 1);
        Comanda c3 = new Comanda();
        c3.adauga(stand.get("combo-ceai-placinta"), 2);
        c3.adauga(stand.get("icetea"), 2);
        Comanda c4 = new Comanda();
        c4.adauga(stand.get("sencha"), 1);
        c4.adauga(stand.get("scone"), 1);
        c4.adauga(stand.get("icetea"), 1);
        Map<String, Integer> dinBonuri = new TreeMap<>();
        for (Comanda c : List.of(c1, c2, c3, c4)) {
            Bon bon = new Bon(c);
            StringBuilder sb = new StringBuilder();
            for (LinieComanda l : c.getLinii()) {
                sb.append(sb.length() == 0 ? "" : ", ").append(l.getCantitate()).append(" x ")
                        .append(l.getProdus().getDenumire());
                dinBonuri.merge(l.getProdus().getDenumire(), l.getCantitate(), Integer::sum);
            }
            System.out.println("Bon nr. " + bon.getNumar() + ": " + sb + " | total " + bon.total() + " lei");
        }
        System.out.println("Unitati vandute, numarate din bonuri: " + dinBonuri);

        System.out.println("\n--- Ordinea 1: naturala (Comparable, alfabetic dupa denumire) ---");
        Catalog.afiseaza(catalog.ordonat());

        System.out.println("\n--- Ordinea 2: Comparator dupa pretul final (crescator) ---");
        Catalog.afiseaza(catalog.ordonat(Comparatori.DUPA_PRET_FINAL));

        System.out.println("\n--- Ordinea 3: Comparator dupa unitati vandute (descrescator) ---");
        for (Produs p : catalog.ordonat(Comparatori.DUPA_VANZARI)) {
            System.out.printf("  %-26s %2d buc.%n", p.getDenumire(), p.getVandute());
        }

        int k = ParametriLab4.TOP_K;
        System.out.println("\n--- top(" + k + ", DUPA_VANZARI), k = 3 + N % 3 ---");
        int loc = 1;
        for (Produs p : catalog.top(k, Comparatori.DUPA_VANZARI)) {
            System.out.printf("  %d. %-26s %2d buc. (din bonuri: %d)%n", loc++, p.getDenumire(),
                    p.getVandute(), dinBonuri.getOrDefault(p.getDenumire(), 0));
        }

        System.out.println("\n--- top(2, ...) cu un Comparator scris ca lambda: cele mai scumpe ---");
        for (Produs p : catalog.top(2, (a, b) -> Double.compare(b.pretFinal(), a.pretFinal()))) {
            System.out.printf("  %-26s %7.2f lei%n", p.getDenumire(), p.pretFinal());
        }
    }
}
