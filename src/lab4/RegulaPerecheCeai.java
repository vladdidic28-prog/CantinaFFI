package lab4;

import java.math.BigDecimal;
import java.math.RoundingMode;

import lab3.BauturaCalda;
import lab3.Comanda;
import lab3.LinieComanda;
import lab3.Patiserie;
import lab3.Produs;

/**
 * Regula proprie a standului din Lucrarea nr. 3, mutata din Comanda intr-o clasa separata:
 * daca in comanda exista cel putin o bautura calda si cel putin o patiserie, o singura
 * bucata din cea mai ieftina patiserie are -25%.
 * Fata de lab3, tipul produsului se recunoaste dupa categorie(), nu printr-un lant de instanceof.
 */
public class RegulaPerecheCeai implements RegulaReducere {

    public static final int PROCENT = 25;

    /** Patiseria care primeste reducerea sau null daca regula nu se activeaza. */
    public Produs patiserieRedusa(Comanda comanda) {
        boolean areBauturaCalda = false;
        Produs ieftina = null;
        for (LinieComanda l : comanda.getLinii()) {
            Produs p = l.getProdus();
            if (BauturaCalda.CATEGORIE.equals(p.categorie())) {
                areBauturaCalda = true;
            } else if (Patiserie.CATEGORIE.equals(p.categorie())
                    && (ieftina == null || p.pretFinal() < ieftina.pretFinal())) {
                ieftina = p;
            }
        }
        return areBauturaCalda ? ieftina : null;
    }

    @Override
    public BigDecimal reducere(Comanda comanda) {
        Produs p = patiserieRedusa(comanda);
        if (p == null) {
            return BigDecimal.ZERO.setScale(2);
        }
        return BigDecimal.valueOf(p.pretFinal())
                .multiply(BigDecimal.valueOf(PROCENT))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }

    @Override
    public String denumire() {
        return "Perechea de ceai";
    }
}
