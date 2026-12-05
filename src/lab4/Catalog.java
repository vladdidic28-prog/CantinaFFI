package lab4;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import lab3.Produs;

/**
 * Catalogul polimorf al standului: detine lista produselor si lucreaza cu ele numai prin
 * tipul Produs. In aceasta clasa nu apare numele niciunei subclase concrete, deci
 * adaugarea unei categorii noi de produse nu o modifica.
 */
public class Catalog {

    private final String denumire;
    private final List<Produs> produse = new ArrayList<>();

    public Catalog(String denumire) {
        if (denumire == null || denumire.isBlank()) {
            throw new IllegalArgumentException("Denumirea catalogului nu poate fi goala.");
        }
        this.denumire = denumire;
    }

    public String getDenumire() {
        return denumire;
    }

    /** Adauga un produs; doua produse egale (equals) nu pot fi in catalog. */
    public void adauga(Produs p) {
        if (p == null) {
            throw new IllegalArgumentException("Produsul nu poate fi null.");
        }
        if (produse.contains(p)) {
            throw new IllegalArgumentException("Produsul exista deja in catalog: " + p.getDenumire());
        }
        produse.add(p);
    }

    public void adaugaToate(Collection<? extends Produs> lista) {
        for (Produs p : lista) {
            adauga(p);
        }
    }

    public List<Produs> getProduse() {
        return Collections.unmodifiableList(produse);
    }

    /** Cauta un produs dupa denumire (fara diferenta litere mari/mici). */
    public Produs cauta(String denumireProdus) {
        for (Produs p : produse) {
            if (p.getDenumire().equalsIgnoreCase(denumireProdus)) {
                return p;
            }
        }
        throw new IllegalArgumentException("Produs inexistent in catalog: " + denumireProdus);
    }

    /** Toate produsele: categoria, pretul de baza si pretul final. */
    public void afiseaza() {
        afiseaza(produse);
    }

    /** Afiseaza o lista de produse in formatul catalogului (folosita si pentru liste ordonate). */
    public static void afiseaza(List<Produs> lista) {
        System.out.printf("%-4s %-26s %-16s %9s %9s %5s%n", "Nr.", "Produs", "Categoria", "Baza", "Final", "Stoc");
        int nr = 1;
        for (Produs p : lista) {
            System.out.printf("%-4d %-26s %-16s %9.2f %9.2f %5d%n",
                    nr++, p.getDenumire(), p.categorie(), p.getPret(), p.pretFinal(), p.getStoc());
        }
    }

    /**
     * Valoarea stocului = suma (pret final x stoc), in BigDecimal, cu 2 zecimale.
     * Produsele fara stoc propriu (stoc derivat din componente) nu se numara a doua oara.
     */
    public BigDecimal valoareStoc() {
        BigDecimal total = BigDecimal.ZERO;
        for (Produs p : produse) {
            if (p.areStocPropriu()) {
                BigDecimal pret = BigDecimal.valueOf(p.pretFinal()).setScale(2, RoundingMode.HALF_UP);
                total = total.add(pret.multiply(BigDecimal.valueOf(p.getStoc())));
            }
        }
        return total.setScale(2, RoundingMode.HALF_UP);
    }

    /** Produsele dintr-o categorie (fara diferenta litere mari/mici). */
    public List<Produs> dinCategoria(String categorie) {
        List<Produs> rezultat = new ArrayList<>();
        for (Produs p : produse) {
            if (p.categorie().equalsIgnoreCase(categorie)) {
                rezultat.add(p);
            }
        }
        return rezultat;
    }
}
