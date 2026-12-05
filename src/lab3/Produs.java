package lab3;

import java.util.Locale;
import java.util.Objects;

/**
 * Superclasa ABSTRACTA a ierarhiei de produse ale standului (Lucrarea nr. 4, Etapa 1).
 * Un produs are un id unic (din contor static), o denumire, un pret de baza si un stoc.
 * Un "produs" generic nu se vinde la stand, deci clasa nu poate fi instantiata:
 * fiecare subclasa concreta este obligata sa-si defineasca pretul final si categoria.
 */
public abstract class Produs implements Comparable<Produs> {

    /** Contor comun tuturor produselor: primul produs creat primeste id = 1. */
    private static int contor = 0;

    private final int id;
    private final String denumire;
    private double pret;
    private int stoc;
    /** Unitati vandute ca produs de sine statator (o linie de bon), pentru topul vanzarilor. */
    private int vandute;

    /** Constructorul principal: aici (si numai aici) se face validarea. Protected: il apeleaza doar subclasele. */
    protected Produs(String denumire, double pret, int stoc) {
        valideaza(denumire, pret, stoc);
        this.id = ++contor; // se atribuie dupa validare: un produs invalid nu "consuma" un id
        this.denumire = denumire.trim();
        this.pret = pret;
        this.stoc = stoc;
    }

    /** Produs fara stoc initial; reutilizeaza constructorul principal prin this(...). */
    protected Produs(String denumire, double pret) {
        this(denumire, pret, 0);
    }

    /** Singurul loc de validare, folosit de constructor si de setPret. */
    private static void valideaza(String denumire, double pret, int stoc) {
        if (denumire == null || denumire.isBlank()) {
            throw new IllegalArgumentException("Denumirea produsului nu poate fi goala.");
        }
        if (Double.isNaN(pret) || pret < 0) {
            throw new IllegalArgumentException("Pretul nu poate fi negativ: " + pret);
        }
        if (stoc < 0) {
            throw new IllegalArgumentException("Stocul nu poate fi negativ: " + stoc);
        }
    }

    /** Rotunjire la 2 zecimale, pentru a evita zgomotul numerelor double (ex. 19.999999). */
    protected static double rotunjeste(double valoare) {
        return Math.round(valoare * 100.0) / 100.0;
    }

    public int getId() {
        return id;
    }

    public String getDenumire() {
        return denumire;
    }

    /** Pretul de baza (neinfluentat de subclase). */
    public double getPret() {
        return pret;
    }

    public void setPret(double pret) {
        valideaza(denumire, pret, stoc);
        this.pret = pret;
    }

    public int getStoc() {
        return stoc;
    }

    /**
     * true daca produsul are stoc propriu (bucati fizice pe raft). Produsele compuse
     * (ex. meniurile combo) au stocul derivat din componente si intorc false, ca stocul
     * sa nu fie numarat de doua ori in valoarea stocului.
     */
    public boolean areStocPropriu() {
        return true;
    }

    public boolean areStoc(int cantitate) {
        return cantitate > 0 && stoc >= cantitate;
    }

    public void scadeStoc(int cantitate) {
        if (!areStoc(cantitate)) {
            throw new IllegalStateException("Stoc insuficient pentru " + denumire
                    + ": cerut " + cantitate + ", disponibil " + stoc);
        }
        stoc -= cantitate;
    }

    public int getVandute() {
        return vandute;
    }

    /** Vizibilitate de pachet: vanzarea se inregistreaza numai prin Comanda.adauga(...). */
    void inregistreazaVanzare(int cantitate) {
        vandute += cantitate;
    }

    /** Pretul final depinde de categorie: fiecare subclasa concreta il calculeaza. */
    public abstract double pretFinal();

    /** Denumirea categoriei produsului (ex. "Bauturi calde"). */
    public abstract String categorie();

    @Override
    public String toString() {
        return String.format("#%d %s (%s) | baza %.2f lei | final %.2f lei | stoc %d",
                id, denumire, categorie(), pret, pretFinal(), getStoc());
    }

    /**
     * Ordinea naturala: alfabetica, dupa denumire, fara diferenta litere mari/mici
     * (aceeasi regula ca in equals, deci ordonarea este consecventa cu egalitatea).
     */
    @Override
    public int compareTo(Produs altul) {
        return denumire.compareToIgnoreCase(altul.denumire);
    }

    /** Egalitate dupa denumire (fara diferenta intre litere mari/mici) si dupa clasa. */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Produs altul = (Produs) o;
        return denumire.equalsIgnoreCase(altul.denumire);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), denumire.toLowerCase(Locale.ROOT));
    }
}
