package packProiektua;

import java.util.Scanner;

public class Teklatua {
    private static Teklatua nireTeklatua = null;
    private Scanner sc;

    private Teklatua() {
        this.sc = new Scanner(System.in);
    }

    public static Teklatua getTeklatua() {
        if (nireTeklatua == null) {
            nireTeklatua = new Teklatua();
        }
        return nireTeklatua;
    }

    public int irakurriOkerrakKudeatuz(String pMezua, int pMin, int pMax) {
        int aukera = -1;
        boolean zuzena = false;

        while (!zuzena) {
            try {
                System.out.print(pMezua + " (" + pMin + "-" + pMax + "): ");
                aukera = Integer.parseInt(sc.nextLine());
                if (aukera >= pMin && aukera <= pMax) {
                    zuzena = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Errorea: Mesedez, sartu zenbaki bat.");
            }
        }
        return aukera;
    }
}
