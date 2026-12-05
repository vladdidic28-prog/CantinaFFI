package lab4;

import java.math.BigDecimal;

import lab3.Comanda;

/**
 * Regula de reducere a standului: primeste comanda si intoarce VALOAREA reducerii
 * (nu totalul redus), in lei, cu 2 zecimale. Intorcand suma reducerii, bonul poate
 * compara regulile intre ele si poate aduna reducerile acordate pe fiecare regula.
 *
 * Interfata are o singura metoda abstracta (interfata functionala), deci o regula
 * se poate scrie si ca expresie lambda.
 */
@FunctionalInterface
public interface RegulaReducere {

    BigDecimal reducere(Comanda comanda);

    /** Denumirea afisata pe bon si in raportul zilei. */
    default String denumire() {
        return "Regula fara denumire";
    }

    /** Ataseaza o denumire unei reguli (de ex. unei expresii lambda, care nu poate avea alte metode). */
    static RegulaReducere numita(String denumire, RegulaReducere regula) {
        return new RegulaReducere() {
            @Override
            public BigDecimal reducere(Comanda comanda) {
                return regula.reducere(comanda);
            }

            @Override
            public String denumire() {
                return denumire;
            }
        };
    }
}
