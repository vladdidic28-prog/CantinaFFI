package lab4;

/**
 * Capacitate: produsul se pregateste in momentul comenzii, iar clientul asteapta.
 * Este interfata, deoarece o au bauturile calde si gustarile (ramuri diferite ale ierarhiei),
 * iar Gustare o combina cu Perisabil - o clasa poate extinde o singura superclasa.
 */
public interface PreparatLaComanda {

    /** Timpul de preparare, in minute. */
    int minutePreparare();

    /** Metoda default: mesajul de asteptare afisat clientului. */
    default String asteptare() {
        return "gata in aproximativ " + minutePreparare() + " min";
    }
}
