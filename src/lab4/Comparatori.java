package lab4;

import java.util.Comparator;

import lab3.Produs;

/**
 * Ordini suplimentare ale produselor, definite in afara clasei Produs (Comparator).
 * La egalitate se foloseste ordinea naturala (alfabetica), ca rezultatul sa fie stabil.
 */
public final class Comparatori {

    /** Crescator dupa pretul final. */
    public static final Comparator<Produs> DUPA_PRET_FINAL =
            Comparator.comparingDouble(Produs::pretFinal).thenComparing(Comparator.naturalOrder());

    /** Dupa numarul de unitati vandute, descrescator (cele mai vandute primele). */
    public static final Comparator<Produs> DUPA_VANZARI =
            Comparator.comparingInt(Produs::getVandute).reversed().thenComparing(Comparator.naturalOrder());

    private Comparatori() {
    }
}
