package lab3;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Catalogul standului "Ceainaria Frunza": produsele individuale (combo-urile se adauga din CombouriFrunza).
 * Fiecare instanta creeaza obiecte noi (stocuri proaspete), utile pentru demonstratii separate.
 *
 * Conceptul: ceainarie cu ceaiuri calde si reci, patiserie si gustari sarate.
 */
public final class StandFrunza {

    private final Map<String, Produs> catalog = new LinkedHashMap<>();
    private final List<Produs> individuale = new ArrayList<>();

    public StandFrunza() {
        // Bauturi calde (nivelul 2 al ramurii Produs -> Bautura -> BauturaCalda)
        adauga("sencha", new BauturaCalda("Ceai verde Sencha", 18.0, 20, 350, Infuzie.VERDE));
        adauga("earlgrey", new BauturaCalda("Earl Grey", 18.0, 20, 350, Infuzie.NEGRU));
        adauga("matcha", new BauturaCalda("Matcha Latte", 22.0, 6, 350, Infuzie.MATCHA));
        adauga("fructe", new BauturaCalda("Ceai de fructe de padure", 18.0, 8, 250, Infuzie.FRUCTE));
        // Bauturi reci
        adauga("icetea", new BauturaRece("Ice tea de piersici", 20.0, 15, 500, true));
        adauga("limonada", new BauturaRece("Limonada cu busuioc", 16.0, 15, 400, false));
        // Patiserie (pretul de baza = lei la 100 g)
        adauga("placinta", new Patiserie("Placinta cu mere", 30.0, 10, 120, false));
        adauga("scone", new Patiserie("Scone cu stafide", 28.0, 8, 90, false));
        // Gustari sarate
        adauga("sandvis", new Gustare("Sandvis cu branza", 24.0, 3, true));
    }

    private void adauga(String cheie, Produs p) {
        catalog.put(cheie, p);
        individuale.add(p);
    }

    /** Inregistreaza in catalog un produs creat in afara standului (de ex. un combo). */
    public void inregistreaza(String cheie, Produs p) {
        catalog.put(cheie, p);
    }

    public Produs get(String cheie) {
        Produs p = catalog.get(cheie);
        if (p == null) {
            throw new IllegalArgumentException("Produs necunoscut: " + cheie);
        }
        return p;
    }

    /** Produsele individuale (fara combo-uri), in ordinea definirii. */
    public List<Produs> produse() {
        return new ArrayList<>(individuale);
    }
}
