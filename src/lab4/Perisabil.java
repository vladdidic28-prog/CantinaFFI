package lab4;

/**
 * Capacitate: produsul are un termen de valabilitate scurt (se prepara la stand si se strica).
 * Este interfata, nu clasa abstracta, deoarece o au produse din ramuri diferite ale ierarhiei
 * (bauturile reci, patiseria, gustarile), care au deja o superclasa si nu au stare comuna aici.
 */
public interface Perisabil {

    /** Termenul de valabilitate, in ore, de la preparare. */
    int termenOre();

    /** Metoda default: produsul trebuie vandut in ziua prepararii (termen de cel mult 24 de ore)? */
    default boolean seVindeInAceeasiZi() {
        return termenOre() <= 24;
    }

    /** Metoda default: textul de pe eticheta. */
    default String eticheta() {
        return seVindeInAceeasiZi()
                ? "valabil " + termenOre() + " h, se vinde azi"
                : "valabil " + termenOre() / 24 + " zile";
    }
}
