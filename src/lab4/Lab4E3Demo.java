package lab4;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;

import lab3.CombouriFrunza;
import lab3.Produs;
import lab3.StandFrunza;

/** Lucrarea nr. 4, Etapa 3: catalogul polimorf. */
public class Lab4E3Demo {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        StandFrunza stand = new StandFrunza();
        CombouriFrunza.adauga(stand);
        Catalog catalog = new Catalog("Ceainaria Frunza");
        catalog.adaugaToate(stand.produse());
        catalog.adaugaToate(CombouriFrunza.lista(stand));

        System.out.println("=== Lab4 - Etapa 3: catalogul polimorf ===");
        catalog.afiseaza();
        System.out.println("Valoarea stocului: " + catalog.valoareStoc() + " lei"
                + " (combo-urile nu se numara: stocul lor este al componentelor)");

        System.out.println("\n--- dinCategoria(\"Bauturi calde\") ---");
        for (Produs p : catalog.dinCategoria("Bauturi calde")) {
            System.out.println("  " + p.getDenumire());
        }
        System.out.println("--- dinCategoria(\"Patiserie\") ---");
        for (Produs p : catalog.dinCategoria("Patiserie")) {
            System.out.println("  " + p.getDenumire());
        }

        System.out.println("\n--- Subclasa noua CeaiVrac: clasa Catalog NU a fost modificata ---");
        catalog.adauga(new CeaiVrac("Sencha vrac", 30.0, 10, 50));
        catalog.afiseaza();
        System.out.println("Valoarea stocului: " + catalog.valoareStoc() + " lei");
        System.out.println("dinCategoria(\"Ceai vrac\"): " + catalog.dinCategoria("Ceai vrac").size() + " produs");

        System.out.println("\n--- Verificare manuala a valorii stocului pentru trei produse ---");
        Catalog mic = new Catalog("Verificare");
        mic.adauga(stand.get("sencha"));
        mic.adauga(stand.get("placinta"));
        mic.adauga(stand.get("scone"));
        BigDecimal manual = BigDecimal.ZERO;
        StringBuilder calcul = new StringBuilder();
        for (Produs p : mic.getProduse()) {
            BigDecimal pret = BigDecimal.valueOf(p.pretFinal()).setScale(2, RoundingMode.HALF_UP);
            BigDecimal v = pret.multiply(BigDecimal.valueOf(p.getStoc()));
            System.out.printf("  %-20s %6s x %2d = %8s lei%n", p.getDenumire(), pret, p.getStoc(), v);
            calcul.append(calcul.length() == 0 ? "" : " + ").append(v);
            manual = manual.add(v);
        }
        System.out.println("  Manual:  " + calcul + " = " + manual.setScale(2, RoundingMode.HALF_UP) + " lei");
        System.out.println("  Catalog.valoareStoc() = " + mic.valoareStoc() + " lei");
        System.out.println("  Coincid? " + (manual.compareTo(mic.valoareStoc()) == 0));
    }
}
