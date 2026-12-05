package lab3;

/**
 * Tipul de infuzie al unei bauturi calde. Enum cu camp si constructor:
 * fiecare tip are un supliment de pret (in lei) fata de pretul de baza al ceaiului.
 */
public enum Infuzie {
    VERDE("ceai verde", 0.0),
    NEGRU("ceai negru", 0.0),
    FRUCTE("ceai de fructe", 1.5),
    MATCHA("matcha", 12.0);

    private final String denumire;
    private final double supliment;

    Infuzie(String denumire, double supliment) {
        this.denumire = denumire;
        this.supliment = supliment;
    }

    public String getDenumire() {
        return denumire;
    }

    public double getSupliment() {
        return supliment;
    }
}
