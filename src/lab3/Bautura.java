package lab3;

/**
 * Categoria "Bauturi": pretul de baza este pentru o portie de 250 ml;
 * fiecare 100 ml in plus (sau in minus) costa 2 lei.
 */
public class Bautura extends Produs {

    private static final int VOLUM_REFERINTA_ML = 250;
    private static final double LEI_PE_ML = 0.02;

    private final int volumMl;

    public Bautura(String denumire, double pret, int stoc, int volumMl) {
        super(denumire, pret, stoc);
        if (volumMl <= 0) {
            throw new IllegalArgumentException("Volumul trebuie sa fie pozitiv: " + volumMl);
        }
        this.volumMl = volumMl;
    }

    public int getVolumMl() {
        return volumMl;
    }

    @Override
    public double pretFinal() {
        return rotunjeste(super.pretFinal() + (volumMl - VOLUM_REFERINTA_ML) * LEI_PE_ML);
    }

    @Override
    public String toString() {
        return super.toString() + " [" + volumMl + " ml]";
    }
}
