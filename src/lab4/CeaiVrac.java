package lab4;

import lab3.Produs;

/**
 * Subclasa noua (Lucrarea nr. 4, verificarea Etapei 3): ceai vrac la punga.
 * Pretul de baza este pentru 100 g; pretul final depinde de gramajul pungii.
 * Clasa Catalog nu a fost modificata pentru a lucra cu aceasta subclasa.
 */
public class CeaiVrac extends Produs {

    public static final String CATEGORIE = "Ceai vrac";

    private final int gramajPunga;

    public CeaiVrac(String denumire, double pretLa100g, int stoc, int gramajPunga) {
        super(denumire, pretLa100g, stoc);
        if (gramajPunga <= 0) {
            throw new IllegalArgumentException("Gramajul trebuie sa fie pozitiv: " + gramajPunga);
        }
        this.gramajPunga = gramajPunga;
    }

    public int getGramajPunga() {
        return gramajPunga;
    }

    @Override
    public double pretFinal() {
        return rotunjeste(getPret() * gramajPunga / 100.0);
    }

    @Override
    public String categorie() {
        return CATEGORIE;
    }

    @Override
    public String toString() {
        return super.toString() + " [punga " + gramajPunga + " g]";
    }
}
