package lab3;

import java.math.BigDecimal;

/**
 * Bonul fiscal al unei comenzi. Numarul vine dintr-un contor static.
 * Relatia Bon - Comanda este AGREGARE: comanda este creata in afara bonului
 * si exista si independent de el (de ex. poate fi verificata sau reluata inainte de emitere).
 * Fiecare al k-lea bon (k = Parametri.K_CADOU) contine un cadou.
 */
public class Bon {

    private static int contor = 0;

    private final int numar;
    private final Comanda comanda;
    private final String cadou; // null daca bonul nu are cadou

    public Bon(Comanda comanda) {
        if (comanda == null || comanda.esteGoala()) {
            throw new IllegalArgumentException("Nu se poate emite bon pentru o comanda goala.");
        }
        this.numar = ++contor;
        this.comanda = comanda;
        this.cadou = (numar % Parametri.K_CADOU == 0) ? Parametri.CADOU : null;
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

    public BigDecimal total() {
        return comanda.total();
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
        System.out.printf("%-48s %9s lei%n", "Subtotal", comanda.subtotalLinii());
        Produs redus = comanda.patiserieCuReducere();
        if (redus != null) {
            System.out.printf("%-48s %9s lei%n",
                    "Reducere 'Perechea de ceai' (" + redus.getDenumire() + ")",
                    "-" + comanda.reducereRegula());
        }
        System.out.printf("%-48s %9s lei%n", "TOTAL", total());
        if (cadou != null) {
            System.out.println("CADOU (bonul nr. " + numar + "): " + cadou);
        }
        System.out.println(linie);
    }
}
