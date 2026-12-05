package lab3;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * O linie a comenzii: un produs si cantitatea comandata.
 * Constructorul NU este public: liniile se creeaza exclusiv in interiorul clasei Comanda
 * (compozitie), nu pot exista independent de o comanda.
 */
public class LinieComanda {

    private final Produs produs;
    private int cantitate;

    // vizibilitate de pachet: numai Comanda (din acelasi pachet) poate crea linii
    LinieComanda(Produs produs, int cantitate) {
        this.produs = produs;
        this.cantitate = cantitate;
    }

    public Produs getProdus() {
        return produs;
    }

    public int getCantitate() {
        return cantitate;
    }

    // vizibilitate de pachet: cantitatea se modifica numai prin Comanda.adauga(...)
    void mareste(int diferenta) {
        cantitate += diferenta;
    }

    /** Pretul unitar final, rotunjit la 2 zecimale. */
    public BigDecimal pretUnitar() {
        return BigDecimal.valueOf(produs.pretFinal()).setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal subtotal() {
        return pretUnitar().multiply(BigDecimal.valueOf(cantitate)).setScale(2, RoundingMode.HALF_UP);
    }
}
