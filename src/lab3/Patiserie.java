package lab3;

/**
 * Categoria "Patiserie": pretul de baza este pretul la 100 g;
 * pretul final depinde de gramajul bucatii.
 */
public class Patiserie extends Produs {

    public static final String CATEGORIE = "Patiserie";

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
