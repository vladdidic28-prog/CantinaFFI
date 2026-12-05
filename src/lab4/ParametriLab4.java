package lab4;

import lab3.Parametri;

/** Marimile Lucrarii nr. 4 care depind de parametrul personal N (din lab3.Parametri). */
public final class ParametriLab4 {

    /** Reducerea regulii "procent fix", in procente: 5 + N % 5. */
    public static final int PROCENT_FIX = 5 + Parametri.N % 5;

    /** Pragul comenzii pentru regula "peste prag", in lei: 100 + 10 * (N % 4). */
    public static final int PRAG_COMANDA = 100 + 10 * (Parametri.N % 4);

    /** Reducerea fixa acordata comenzilor care depasesc pragul, in lei (decizia standului). */
    public static final int REDUCERE_PESTE_PRAG = 15;

    /** Cate produse afiseaza topul: 3 + N % 3. */
    public static final int TOP_K = 3 + Parametri.N % 3;

    private ParametriLab4() {
    }
}
