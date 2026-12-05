package lab3;

/**
 * Tipul de infuzie al unei bauturi calde. Enum cu campuri si constructor:
 * fiecare tip are un supliment de pret (in lei) fata de pretul de baza al ceaiului
 * si un timp de infuzare, in minute (Lucrarea nr. 4: folosit de interfata PreparatLaComanda).
 */
public enum Infuzie {
    VERDE("ceai verde", 0.0, 3),
    NEGRU("ceai negru", 0.0, 4),
    FRUCTE("ceai de fructe", 1.5, 6),
    MATCHA("matcha", 12.0, 2);

    private final String denumire;
    private final double supliment;
    private final int minuteInfuzare;

    Infuzie(String denumire, double supliment, int minuteInfuzare) {
        this.denumire = denumire;
        this.supliment = supliment;
        this.minuteInfuzare = minuteInfuzare;
    }

    public int getMinuteInfuzare() {
        return minuteInfuzare;
    }

    public String getDenumire() {
        return denumire;
    }

    public double getSupliment() {
        return supliment;
    }
}
