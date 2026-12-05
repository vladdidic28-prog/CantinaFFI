package lab4;

import java.util.List;
import java.util.Locale;

import lab3.Produs;
import lab3.StandFrunza;

/**
 * Lucrarea nr. 4, Etapa 2: interfetele standului.
 * instanceof se foloseste NUMAI pentru interfete (intrebam daca produsul are o capacitate),
 * niciodata pentru clase concrete.
 */
public class Lab4E2Demo {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        List<Produs> produse = new StandFrunza().produse();
        System.out.println("=== Lab4 - Etapa 2: capacitatile produselor ===");
        for (Produs p : produse) {
            StringBuilder cap = new StringBuilder();
            if (p instanceof Perisabil per) {
                cap.append(" | perisabil: ").append(per.eticheta());
            }
            if (p instanceof PreparatLaComanda prep) {
                cap.append(" | la comanda: ").append(prep.asteptare());
            }
            if (cap.length() == 0) {
                cap.append(" | fara capacitati speciale");
            }
            System.out.printf("%-26s (%s)%s%n", p.getDenumire(), p.categorie(), cap);
        }

        System.out.println("\n--- Cate produse are fiecare capacitate ---");
        int perisabile = 0;
        int laComanda = 0;
        int ambele = 0;
        for (Produs p : produse) {
            boolean a = p instanceof Perisabil;
            boolean b = p instanceof PreparatLaComanda;
            if (a) perisabile++;
            if (b) laComanda++;
            if (a && b) ambele++;
        }
        System.out.println("Perisabil: " + perisabile + ", PreparatLaComanda: " + laComanda
                + ", ambele interfete: " + ambele);

        System.out.println("\n--- Metoda default din interfata, apelata prin tipul interfetei ---");
        for (Produs p : produse) {
            if (p instanceof Perisabil per && per.seVindeInAceeasiZi()) {
                System.out.println("De vandut azi: " + p.getDenumire() + " (" + per.termenOre() + " h)");
            }
        }
    }
}
