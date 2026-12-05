package lab3;

/**
 * Parametrii personali ai studentului (Lucrarea nr. 3).
 * N = numarul de ordine in catalogul grupei. Cele trei marimi derivate
 * sunt constante static final si apar pe foaia de titlu a raportului.
 */
public final class Parametri {

    /** Numarul de ordine in catalog (de inlocuit cu valoarea proprie). */
    public static final int N = 7;

    /** Numarul minim de produse distincte in stand: 6 + N % 3. */
    public static final int MIN_PRODUSE = 6 + N % 3;

    /** Reducerea aplicata meniului combo, in procente: 10 + N % 6. */
    public static final int REDUCERE_COMBO = 10 + N % 6;

    /** Fiecare al k-lea bon emis primeste un cadou: k = 3 + N % 4. */
    public static final int K_CADOU = 3 + N % 4;

    public static final String DENUMIRE_STAND = "Ceainaria Frunza";

    public static final String CADOU = "un plic de ceai Sencha de incercare";

    private Parametri() {
        // clasa utilitara: nu se instantiaza
    }
}
