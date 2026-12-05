package lab3;

import lab4.Perisabil;

/**
 * Categoria "Patiserie": pretul de baza este pretul la 100 g;
 * pretul final depinde de gramajul bucatii.
 */
public class Patiserie extends Produs implements Perisabil {

    public static final String CATEGORIE = "Patiserie";

    /** Patiseria proaspata se pastreaza 2 zile; cea vegana (fara oua si lapte) 3 zile. */
    private static final int TERMEN_ORE = 48;
    private static final int TERMEN_ORE_VEGANA = 72;

    private final int gramaj;
    private final boolean vegana;

    public Patiserie(String denumire, double pretLa100g, int stoc, int gramaj, boolean vegana) {
        super(denumire, pretLa100g, stoc);
        if (gramaj <= 0) {
            throw new IllegalArgumentException("Gramajul trebuie sa fie pozitiv: " + gramaj);
        }
        this.gramaj = gramaj;
        this.vegana = vegana;
    }

    public int getGramaj() {
        return gramaj;
    }

    public boolean isVegana() {
        return vegana;
    }

    @Override
    public int termenOre() {
        return vegana ? TERMEN_ORE_VEGANA : TERMEN_ORE;
    }

    @Override
    public String categorie() {
        return CATEGORIE;
    }

    @Override
    public double pretFinal() {
        return rotunjeste(getPret() * gramaj / 100.0);
    }

    @Override
    public String toString() {
        return super.toString() + " [" + gramaj + " g" + (vegana ? ", vegana" : "") + "]";
    }
}
