package lab3;

/** Al doilea nivel al ramurii: Produs -> Bautura -> BauturaCalda. */
public class BauturaCalda extends Bautura {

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
