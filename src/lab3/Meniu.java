package lab3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Meniu = denumire + produse create in afara lui (agregare).
 * Meniul nu creeaza si nu "detine" produsele: acestea pot fi in mai multe meniuri
 * si raman in viata dupa disparitia meniului.
 */
public class Meniu {

    private final String denumire;
    private final List<Produs> produse = new ArrayList<>();

    public Meniu(String denumire) {
        if (denumire == null || denumire.isBlank()) {
            throw new IllegalArgumentException("Denumirea meniului nu poate fi goala.");
        }
        this.denumire = denumire;
    }

    public String getDenumire() {
        return denumire;
    }

    /** Primeste un produs deja existent (creat in afara meniului). */
    public void adaugaProdus(Produs p) {
        if (p == null) {
            throw new IllegalArgumentException("Produsul nu poate fi null.");
        }
        if (!produse.contains(p)) {
            produse.add(p);
        }
    }

    public List<Produs> getProduse() {
        return Collections.unmodifiableList(produse);
    }

    public void afiseaza() {
        System.out.println("== " + denumire + " ==");
        for (Produs p : produse) {
            System.out.printf("   %-24s %7.2f lei%n", p.getDenumire(), p.pretFinal());
        }
    }
}
