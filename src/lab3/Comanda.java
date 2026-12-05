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
 * Regula proprie a standului ("Perechea de ceai"): daca in comanda exista cel putin o bautura
 * calda si cel putin o patiserie, o singura bucata din cea mai ieftina patiserie are -25%.
 * Regula sta in Comanda deoarece depinde de continutul comenzii in ansamblu.
 */
public class Comanda {

    /** Procentul reducerii din regula proprie. */
    public static final int REDUCERE_PERECHE_PROCENT = 25;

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

    /** Patiseria cea mai ieftina din comanda, daca regula "Perechea de ceai" este activa; altfel null. */
    public Produs patiserieCuReducere() {
        boolean areBauturaCalda = false;
        Produs ieftina = null;
        for (LinieComanda l : linii) {
            Produs p = l.getProdus();
            if (p instanceof BauturaCalda) {
                areBauturaCalda = true;
            } else if (p instanceof Patiserie
                    && (ieftina == null || p.pretFinal() < ieftina.pretFinal())) {
                ieftina = p;
            }
        }
        return areBauturaCalda ? ieftina : null;
    }

    /** Valoarea reducerii date de regula proprie (0.00 daca regula nu se activeaza). */
    public BigDecimal reducereRegula() {
        Produs p = patiserieCuReducere();
        if (p == null) {
            return BigDecimal.ZERO.setScale(2);
        }
        return BigDecimal.valueOf(p.pretFinal())
                .multiply(BigDecimal.valueOf(REDUCERE_PERECHE_PROCENT))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }

    /** Totalul de plata, rotunjit la doua zecimale. */
    public BigDecimal total() {
        return subtotalLinii().subtract(reducereRegula()).setScale(2, RoundingMode.HALF_UP);
    }
}
