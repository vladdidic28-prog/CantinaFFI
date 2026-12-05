package lab3;

/**
 * Nivelul intermediar al ramurii bauturilor: pretul de baza este pentru o portie de 250 ml;
 * fiecare 100 ml in plus (sau in minus) costa 2 lei.
 * Clasa este ABSTRACTA: la stand orice bautura este fie calda, fie rece; categoria()
 * ramane neimplementata aici si o definesc BauturaCalda si BauturaRece.
 */
public abstract class Bautura extends Produs {

    private static final int VOLUM_REFERINTA_ML = 250;
    private static final double LEI_PE_ML = 0.02;

    private final int volumMl;

    protected Bautura(String denumire, double pret, int stoc, int volumMl) {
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
        return rotunjeste(getPret() + (volumMl - VOLUM_REFERINTA_ML) * LEI_PE_ML);
    }

    @Override
    public String toString() {
        return super.toString() + " [" + volumMl + " ml]";
    }
}
