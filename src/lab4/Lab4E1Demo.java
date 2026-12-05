package lab4;

import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import lab3.Bautura;
import lab3.CombouriFrunza;
import lab3.Produs;
import lab3.StandFrunza;

/** Lucrarea nr. 4, Etapa 1: Produs (si Bautura) sunt abstracte; produsele se afiseaza cu categoria. */
public class Lab4E1Demo {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        System.out.println("=== Lab4 - Etapa 1: produsul abstract ===");
        System.out.println("Produs este abstracta?  " + Modifier.isAbstract(Produs.class.getModifiers()));
        System.out.println("Bautura este abstracta? " + Modifier.isAbstract(Bautura.class.getModifiers()));
        // Produs p = new Produs("Test", 10, 1);   // nu se compileaza: Produs is abstract
        // Bautura b = new Bautura("Apa", 5, 1, 250); // nu se compileaza: Bautura is abstract

        StandFrunza stand = new StandFrunza();
        CombouriFrunza.adauga(stand);
        List<Produs> toate = new ArrayList<>(stand.produse());
        toate.addAll(CombouriFrunza.lista(stand));

        System.out.println("\n--- Toate produsele standului, cu categoria lor ---");
        for (Produs p : toate) {
            System.out.println(p);
        }

        System.out.println("\n--- categorie() si pretFinal() apelate prin referinta de tip Produs ---");
        for (Produs p : toate) {
            System.out.printf("%-26s %-16s %7.2f lei%n", p.getDenumire(), p.categorie(), p.pretFinal());
        }
    }
}
