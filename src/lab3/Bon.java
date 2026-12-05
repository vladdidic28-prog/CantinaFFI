package lab3;

import java.math.BigDecimal;
import java.math.RoundingMode;

import lab4.RegulaReducere;

/**
 * Bonul fiscal al unei comenzi. Numarul vine dintr-un contor static.
 * Relatia Bon - Comanda este AGREGARE: comanda este creata in afara bonului
 * si exista si independent de el (de ex. poate fi verificata sau reluata inainte de emitere).
 * Fiecare al k-lea bon (k = Parametri.K_CADOU) contine un cadou.
 *
 * Lucrarea nr. 4: bonul primeste regulile de reducere ca parametru (interfata RegulaReducere)
 * si o aplica pe cea mai avantajoasa pentru client. Adaugarea unei reguli noi nu modifica Bon.
 */
public class Bon {

    private static int contor = 0;

    private final int numar;
    private final Comanda comanda;
    private final String cadou; // null daca bonul nu are cadou
    private final RegulaReducere regulaAplicata; // null daca nicio regula nu da reducere
    private final BigDecimal reducere;

    /**
     * @param comanda comanda (nevida)
     * @param reguli  regulile disponibile pentru aceasta comanda (pot lipsi);
     *                se aplica una singura: cea cu reducerea cea mai mare
     */
    public Bon(Comanda comanda, RegulaReducere... reguli) {
        if (comanda == null || comanda.esteGoala()) {
            throw new IllegalArgumentException("Nu se poate emite bon pentru o comanda goala.");
        }
        this.numar = ++contor;
        this.comanda = comanda;
        this.cadou = (numar % Parametri.K_CADOU == 0) ? Parametri.CADOU : null;

        BigDecimal subtotal = comanda.subtotalLinii();
        RegulaReducere cea = null;
        BigDecimal maxim = BigDecimal.ZERO.setScale(2);
        for (RegulaReducere r : reguli) {
            BigDecimal v = r.reducere(comanda);
            if (v == null || v.signum() < 0) {
                v = BigDecimal.ZERO;
            }
            v = v.min(subtotal).setScale(2, RoundingMode.HALF_UP); // reducerea nu depaseste subtotalul
            if (v.compareTo(maxim) > 0) {
                maxim = v;
                cea = r;
            }
        }
        this.regulaAplicata = cea;
        this.reducere = maxim;
    }

    public int getNumar() {
        return numar;
    }

    public Comanda getComanda() {
        return comanda;
    }

    public String getCadou() {
        return cadou;
    }

    /** Regula aplicata sau null. */
    public RegulaReducere getRegulaAplicata() {
        return regulaAplicata;
    }

    public BigDecimal getReducere() {
        return reducere;
    }

    public BigDecimal subtotal() {
        return comanda.subtotalLinii();
    }

    public BigDecimal total() {
        return subtotal().subtract(reducere).setScale(2, RoundingMode.HALF_UP);
    }

    public void afiseaza() {
        String linie = "-".repeat(62);
        System.out.println(linie);
        System.out.printf("%s - BON NR. %d%n", Parametri.DENUMIRE_STAND, numar);
        System.out.println(linie);
        for (LinieComanda l : comanda.getLinii()) {
            System.out.printf("%-33s %2d x %7s = %9s lei%n",
                    l.getProdus().getDenumire(), l.getCantitate(), l.pretUnitar(), l.subtotal());
        }
        System.out.println(linie);
        System.out.printf("%-48s %9s lei%n", "Subtotal", subtotal());
        if (regulaAplicata != null) {
            System.out.printf("%-48s %9s lei%n", "Reducere '" + regulaAplicata.denumire() + "'", "-" + reducere);
        }
        System.out.printf("%-48s %9s lei%n", "TOTAL", total());
        if (cadou != null) {
            System.out.println("CADOU (bonul nr. " + numar + "): " + cadou);
        }
        System.out.println(linie);
    }
}
