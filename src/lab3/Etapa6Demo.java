package lab3;

import java.util.Locale;

/** Etapa 6: agregarea (meniuri) si meniul combo. */
public class Etapa6Demo {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        StandFrunza stand = new StandFrunza();
        CombouriFrunza.adauga(stand);

        System.out.println("=== Etapa 6.1: agregarea (Meniu are produse create in afara lui) ===");
        Produs sencha = stand.get("sencha");
        Produs scone = stand.get("scone");
        Produs sandvis = stand.get("sandvis");
        Produs earlGrey = stand.get("earlgrey");
        Produs placinta = stand.get("placinta");
        Produs limonada = stand.get("limonada");

        Meniu meniuDimineata = new Meniu("Meniul diminetii");
        meniuDimineata.adaugaProdus(sencha);
        meniuDimineata.adaugaProdus(scone);
        meniuDimineata.adaugaProdus(sandvis);

        Meniu meniuZilei = new Meniu("Meniul zilei");
        meniuZilei.adaugaProdus(earlGrey);
        meniuZilei.adaugaProdus(sencha);   // acelasi obiect ca in meniul diminetii
        meniuZilei.adaugaProdus(placinta);
        meniuZilei.adaugaProdus(limonada);

        System.out.println("\n(1) Acelasi obiect produs se afla in doua meniuri:");
        meniuDimineata.afiseaza();
        meniuZilei.afiseaza();
        boolean acelasiObiect = meniuDimineata.getProduse().get(0) == meniuZilei.getProduse().get(1);
        System.out.println("Sencha din ambele meniuri este acelasi obiect (==)? " + acelasiObiect);

        System.out.println("\n(2) Modificarea pretului prin setter se vede in ambele meniuri:");
        System.out.println("Pret de baza Sencha: 18.00 -> 21.00");
        sencha.setPret(21.0);
        meniuDimineata.afiseaza();
        meniuZilei.afiseaza();

        System.out.println("\n(3) Dupa meniuDimineata = null, produsele exista in continuare:");
        meniuDimineata = null;
        System.out.println("meniuDimineata == null? " + (meniuDimineata == null));
        System.out.println("Produsul Sencha exista: " + sencha);
        Comanda c = new Comanda();
        c.adauga(sencha, 1);
        c.adauga(scone, 1);
        System.out.println("Comanda cu produse din meniul disparut: total " + c.total() + " lei");
        meniuZilei.afiseaza(); // meniul ramas inca contine Sencha

        System.out.println("\n=== Etapa 6.2: meniul combo (este un Produs si are produse) ===");
        MeniuCombo combo = (MeniuCombo) stand.get("combo-ceai-placinta");
        System.out.println(combo);
        System.out.println("Componente: " + earlGrey.getDenumire() + " (" + earlGrey.pretFinal() + ") + "
                + placinta.getDenumire() + " (" + placinta.pretFinal() + ")");
        System.out.printf("Calcul manual: (%.2f + %.2f) * (1 - %d/100) = %.2f * %.2f = %.2f lei%n",
                earlGrey.pretFinal(), placinta.pretFinal(), Parametri.REDUCERE_COMBO,
                combo.sumaComponente(), (100 - Parametri.REDUCERE_COMBO) / 100.0, combo.pretFinal());
        System.out.println("Este un Produs? " + (combo instanceof Produs));

        System.out.println("\n--- Stocul combo-ului = minimul stocurilor componentelor ---");
        System.out.println("Stoc Earl Grey: " + earlGrey.getStoc() + ", Placinta: " + placinta.getStoc()
                + " => stoc combo: " + combo.getStoc());
        Comanda cc = new Comanda();
        cc.adauga(combo, 2);
        System.out.println("Dupa vanzarea a 2 combo: Earl Grey " + earlGrey.getStoc()
                + ", Placinta " + placinta.getStoc() + ", stoc combo " + combo.getStoc());
        System.out.println("Total comanda: " + cc.total() + " lei");

        System.out.println("\n--- Combo cu o componenta epuizata este refuzat ---");
        MeniuCombo comboSandvis = (MeniuCombo) stand.get("combo-sandvis-ceai");
        Comanda epuizare = new Comanda();
        epuizare.adauga(sandvis, 3); // Sandvis ramane la stoc 0
        System.out.println("Stoc Sandvis: " + sandvis.getStoc() + ", stoc combo: " + comboSandvis.getStoc());
        Comanda refuzata = new Comanda();
        boolean ok = refuzata.adauga(comboSandvis, 1);
        System.out.println("Combo acceptat? " + ok + "; stoc Sencha neschimbat: " + sencha.getStoc());
    }
}
