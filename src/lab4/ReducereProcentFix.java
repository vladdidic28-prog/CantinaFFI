package lab4;

import java.math.BigDecimal;
import java.math.RoundingMode;

import lab3.Comanda;

/** Reducere de un procent fix din totalul comenzii (la stand: 5 + N % 5 = 7%). */
public class ReducereProcentFix implements RegulaReducere {

    private final int procent;

    public ReducereProcentFix(int procent) {
        if (procent <= 0 || procent >= 100) {
            throw new IllegalArgumentException("Procent invalid: " + procent);
        }
        this.procent = procent;
    }

    @Override
    public BigDecimal reducere(Comanda comanda) {
        return comanda.subtotalLinii()
                .multiply(BigDecimal.valueOf(procent))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }

    @Override
    public String denumire() {
        return "Procent fix " + procent + "%";
    }
}
