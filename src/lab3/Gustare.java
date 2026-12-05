package lab3;

/** Categoria "Gustari sarate": pretul creste daca gustarea se serveste incalzita. */
public class Gustare extends Produs {

    public static final String CATEGORIE = "Gustari sarate";

    private static final double SUPLIMENT_INCALZIRE = 2.5;

    private final boolean incalzita;

    public Gustare(String denumire, double pret, int stoc, boolean incalzita) {
        super(denumire, pret, stoc);
        this.incalzita = incalzita;
    }

    public boolean isIncalzita() {
        return incalzita;
    }

    @Override
    public String categorie() {
        return CATEGORIE;
    }

    @Override
    public double pretFinal() {
        double supliment = incalzita ? SUPLIMENT_INCALZIRE : 0.0;
        return rotunjeste(getPret() + supliment);
    }

    @Override
    public String toString() {
        return super.toString() + (incalzita ? " [incalzita]" : " [la temperatura camerei]");
    }
}
