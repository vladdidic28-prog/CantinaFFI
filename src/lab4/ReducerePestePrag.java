package lab4;

import java.math.BigDecimal;

import lab3.Comanda;

/**
 * Reducere fixa pentru comenzile care depasesc un prag
 * (la stand: peste 100 + 10 * (N % 4) = 130 lei, reducerea este de 15 lei).
 */
public class ReducerePestePrag implements RegulaReducere {

    private final BigDecimal prag;
    private final BigDecimal suma;

    public ReducerePestePrag(int pragLei, int sumaLei) {
        if (pragLei <= 0 || sumaLei <= 0) {
            throw new IllegalArgumentException("Pragul si suma trebuie sa fie pozitive.");
        }
        this.prag = BigDecimal.valueOf(pragLei).setScale(2);
        this.suma = BigDecimal.valueOf(sumaLei).setScale(2);
    }

    @Override
    public BigDecimal reducere(Comanda comanda) {
        BigDecimal subtotal = comanda.subtotalLinii();
        if (subtotal.compareTo(prag) > 0) {
            return suma.min(subtotal);
        }
        return BigDecimal.ZERO.setScale(2);
    }

    @Override
    public String denumire() {
        return "Peste " + prag.intValue() + " lei: -" + suma.intValue() + " lei";
    }
}
