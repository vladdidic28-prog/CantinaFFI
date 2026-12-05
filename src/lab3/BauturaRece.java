package lab3;

import lab4.Perisabil;

/** Al doilea nivel al ramurii: Produs -> Bautura -> BauturaRece. */
public class BauturaRece extends Bautura implements Perisabil {

    public static final String CATEGORIE = "Bauturi reci";

    private static final double SUPLIMENT_SIROP = 3.0;
    /** Bauturile reci se prepara la stand (fresh), fara conservanti. */
    private static final int TERMEN_ORE = 24;

    private final boolean cuSirop;

    public BauturaRece(String denumire, double pret, int stoc, int volumMl, boolean cuSirop) {
        super(denumire, pret, stoc, volumMl);
        this.cuSirop = cuSirop;
    }

    public boolean isCuSirop() {
        return cuSirop;
    }

    @Override
    public int termenOre() {
        return TERMEN_ORE;
    }

    @Override
    public String categorie() {
        return CATEGORIE;
    }

    @Override
    public double pretFinal() {
        double supliment = cuSirop ? SUPLIMENT_SIROP : 0.0;
        return rotunjeste(super.pretFinal() + supliment);
    }

    @Override
    public String toString() {
        return super.toString() + " [rece" + (cuSirop ? ", cu sirop" : "") + "]";
    }
}
