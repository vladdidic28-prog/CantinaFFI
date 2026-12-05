package lab3;

import java.util.ArrayList;
import java.util.List;

/**
 * Creeaza combo-urile standului din produsele deja existente in catalog (agregare):
 * componentele sunt aceleasi obiecte ca in catalog, deci stocul lor este comun.
 */
public final class CombouriFrunza {

    private CombouriFrunza() {
    }

    /** Adauga in stand cele trei combo-uri si le inregistreaza in catalog. */
    public static void adauga(StandFrunza stand) {
        MeniuCombo c1 = new MeniuCombo("Combo Ceai si Placinta");
        c1.adaugaComponenta(stand.get("earlgrey"));
        c1.adaugaComponenta(stand.get("placinta"));
        stand.inregistreaza("combo-ceai-placinta", c1);

        MeniuCombo c2 = new MeniuCombo("Combo Matcha si Scone");
        c2.adaugaComponenta(stand.get("matcha"));
        c2.adaugaComponenta(stand.get("scone"));
        stand.inregistreaza("combo-matcha-scone", c2);

        MeniuCombo c3 = new MeniuCombo("Combo Sandvis si Ceai");
        c3.adaugaComponenta(stand.get("sandvis"));
        c3.adaugaComponenta(stand.get("sencha"));
        stand.inregistreaza("combo-sandvis-ceai", c3);
    }

    /** Cele trei combo-uri, in ordinea definirii. */
    public static List<MeniuCombo> lista(StandFrunza stand) {
        List<MeniuCombo> rezultat = new ArrayList<>();
        rezultat.add((MeniuCombo) stand.get("combo-ceai-placinta"));
        rezultat.add((MeniuCombo) stand.get("combo-matcha-scone"));
        rezultat.add((MeniuCombo) stand.get("combo-sandvis-ceai"));
        return rezultat;
    }
}
