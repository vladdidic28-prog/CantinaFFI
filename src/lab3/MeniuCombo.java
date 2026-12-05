package lab3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Meniul combo este un Produs (se comanda ca orice produs) si, totodata, are produse
 * (agregare: componentele sunt create in afara combo-ului si pot exista si fara el).
 *
 * Stocul unui combo nu este propriu: este stocul componentei cea mai putin disponibila.
 * Vanzarea unui combo scade stocul fiecarei componente; daca o componenta s-a terminat,
 * combo-ul nu se vinde.
 */
public class MeniuCombo extends Produs {

    public static final String CATEGORIE = "Meniuri combo";

    private final List<Produs> componente = new ArrayList<>();

    public MeniuCombo(String denumire) {
        super(denumire, 0.0, 0);
    }

    public void adaugaComponenta(Produs p) {
        if (p == null) {
            throw new IllegalArgumentException("Componenta nu poate fi null.");
        }
        if (!p.areStocPropriu()) { // lab4: fara instanceof pe clasa concreta
            throw new IllegalArgumentException("Un combo nu poate contine un produs compus (alt combo).");
        }
        if (componente.contains(p)) {
            throw new IllegalArgumentException("Componenta exista deja in combo: " + p.getDenumire());
        }
        componente.add(p);
    }

    public List<Produs> getComponente() {
        return Collections.unmodifiableList(componente);
    }

    /** Suma preturilor finale ale componentelor, fara reducere. */
    public double sumaComponente() {
        double suma = 0;
        for (Produs p : componente) {
            suma += p.pretFinal();
        }
        return rotunjeste(suma);
    }

    @Override
    public String categorie() {
        return CATEGORIE;
    }

    @Override
    public double pretFinal() {
        return rotunjeste(sumaComponente() * (100 - Parametri.REDUCERE_COMBO) / 100.0);
    }

    /** Pretul de baza al combo-ului = suma preturilor finale ale componentelor, fara reducere. */
    @Override
    public double getPret() {
        return sumaComponente();
    }

    @Override
    public boolean areStocPropriu() {
        return false;
    }

    @Override
    public void setPret(double pret) {
        throw new UnsupportedOperationException("Pretul combo-ului rezulta din componente.");
    }

    @Override
    public int getStoc() {
        if (componente.isEmpty()) {
            return 0;
        }
        int minim = Integer.MAX_VALUE;
        for (Produs p : componente) {
            minim = Math.min(minim, p.getStoc());
        }
        return minim;
    }

    @Override
    public boolean areStoc(int cantitate) {
        if (componente.isEmpty() || cantitate <= 0) {
            return false;
        }
        for (Produs p : componente) {
            if (!p.areStoc(cantitate)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void scadeStoc(int cantitate) {
        if (!areStoc(cantitate)) {
            throw new IllegalStateException("Combo indisponibil: " + getDenumire());
        }
        for (Produs p : componente) {
            p.scadeStoc(cantitate);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Produs p : componente) {
            if (sb.length() > 0) {
                sb.append(" + ");
            }
            sb.append(p.getDenumire());
        }
        return String.format("#%d %s (%s) | suma componente %.2f lei | -%d%% | final %.2f lei | stoc %d [combo: %s]",
                getId(), getDenumire(), categorie(), sumaComponente(), Parametri.REDUCERE_COMBO,
                pretFinal(), getStoc(), sb);
    }
}
