package lab3;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Comanda CONTINE liniile ei (compozitie): liniile se creeaza aici, in adauga(...),
 * si dispar odata cu comanda. Produsele din linii, in schimb, exista independent de comanda.
 *
 * Lucrarea nr. 4: regula proprie "Perechea de ceai" a fost mutata din Comanda in clasa
 * lab4.RegulaPerecheCeai; reducerile se aleg acum de bon (interfata RegulaReducere).
 */
public class Comanda {

    private final List<LinieComanda> linii = new ArrayList<>();

    /**
     * Adauga un produs. Daca stocul nu ajunge, produsul se refuza cu un mesaj (fara exceptie),
     * iar stocul ramane neschimbat.
     *
     * @return true daca produsul a fost adaugat, false daca a fost refuzat
     */
    public boolean adauga(Produs p, int cantitate) {
        if (p == null || cantitate <= 0) {
            throw new IllegalArgumentException("Produs lipsa sau cantitate invalida.");
        }
        if (!p.areStoc(cantitate)) {
            System.out.printf("  [REFUZAT] %s: cerut %d, disponibil %d%n",
                    p.getDenumire(), cantitate, p.getStoc());
            return false;
        }
        p.scadeStoc(cantitate);
        p.inregistreazaVanzare(cantitate);
        LinieComanda existenta = gasesteLinie(p);
        if (existenta != null) {
            existenta.mareste(cantitate); // acelasi produs (equals) => aceeasi linie
        } else {
            linii.add(new LinieComanda(p, cantitate));
        }
        return true;
    }

    private LinieComanda gasesteLinie(Produs p) {
        for (LinieComanda l : linii) {
            if (l.getProdus().equals(p)) {
                return l;
            }
        }
        return null;
    }

    public List<LinieComanda> getLinii() {
        return Collections.unmodifiableList(linii);
    }

    public boolean esteGoala() {
        return linii.isEmpty();
    }

    /** Suma subtotalurilor liniilor, inainte de reduceri. */
    public BigDecimal subtotalLinii() {
        BigDecimal suma = BigDecimal.ZERO;
        for (LinieComanda l : linii) {
            suma = suma.add(l.subtotal());
        }
        return suma.setScale(2, RoundingMode.HALF_UP);
    }

    /** Totalul comenzii, fara reduceri (reducerea o aplica bonul). */
    public BigDecimal total() {
        return subtotalLinii();
    }
}
