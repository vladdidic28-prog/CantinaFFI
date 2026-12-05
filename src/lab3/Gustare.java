package lab3;

import lab4.Perisabil;
import lab4.PreparatLaComanda;

/**
 * Categoria "Gustari sarate": pretul creste daca gustarea se serveste incalzita.
 * Gustarea are ambele capacitati: se strica repede (Perisabil) si se pregateste la comanda.
 */
public class Gustare extends Produs implements Perisabil, PreparatLaComanda {

    public static final String CATEGORIE = "Gustari sarate";

    private static final double SUPLIMENT_INCALZIRE = 2.5;
    private static final int TERMEN_ORE = 12;
    private static final int MINUTE_INCALZIRE = 5;
    private static final int MINUTE_SERVIRE_RECE = 1;

    private final boolean incalzita;

    public Gustare(String denumire, double pret, int stoc, boolean incalzita) {
        super(denumire, pret, stoc);
        this.incalzita = incalzita;
    }

    public boolean isIncalzita() {
        return incalzita;
    }

    @Override
    public int termenOre() {
        return TERMEN_ORE;
    }

    @Override
    public int minutePreparare() {
        return incalzita ? MINUTE_INCALZIRE : MINUTE_SERVIRE_RECE;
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
