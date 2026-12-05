package lab3;

import lab4.PreparatLaComanda;

/** Al doilea nivel al ramurii: Produs -> Bautura -> BauturaCalda. Se prepara la comanda. */
public class BauturaCalda extends Bautura implements PreparatLaComanda {

    public static final String CATEGORIE = "Bauturi calde";

    private final Infuzie infuzie;

    public BauturaCalda(String denumire, double pret, int stoc, int volumMl, Infuzie infuzie) {
        super(denumire, pret, stoc, volumMl);
        if (infuzie == null) {
            throw new IllegalArgumentException("Infuzia nu poate fi null.");
        }
        this.infuzie = infuzie;
    }

    public Infuzie getInfuzie() {
        return infuzie;
    }

    /** Timpul de infuzare depinde de tipul de ceai (din enum). */
    @Override
    public int minutePreparare() {
        return infuzie.getMinuteInfuzare();
    }

    @Override
    public String categorie() {
        return CATEGORIE;
    }

    @Override
    public double pretFinal() {
        return rotunjeste(super.pretFinal() + infuzie.getSupliment());
    }

    @Override
    public String toString() {
        return super.toString() + " [cald, " + infuzie.getDenumire() + "]";
    }
}
