package packProiektua;

import java.util.ArrayList;
import java.util.Iterator;

public class BotikaKutxa {
    private static BotikaKutxa nireKutxa = null;
    private ArrayList<Botika> botikaZerrenda;

    private BotikaKutxa() {
        this.botikaZerrenda = new ArrayList<Botika>();
        botikaZerrenda.add(new Botika("Jarabea", 20));
        botikaZerrenda.add(new Botika("Pastilla", 50));
    }

    public static BotikaKutxa getKutxa() {
        if (nireKutxa == null) nireKutxa = new BotikaKutxa();
        return nireKutxa;
    }

    public Botika getBotika(String pIzena) {
        Iterator<Botika> itr = botikaZerrenda.iterator();
        while (itr.hasNext()) {
            Botika b = itr.next();
            if (b.getIzena().equals(pIzena)) {
                return b;
            }
        }
        return null;
    }

    public void erakutsiBotikak() {
        System.out.println("--- BOTIKA KUTXA ---");
        if (botikaZerrenda.isEmpty()) {
            System.out.println("Kutxa hutsik dago.");
        } else {
            for (int i = 0; i < botikaZerrenda.size(); i++) {
                Botika b = botikaZerrenda.get(i);
                System.out.println(i + ". " + b.getIzena() + " (Osasuna +" + b.getBalioa() + ")");
            }
            System.out.println(botikaZerrenda.size() + ". Atzera");
        }
    }
    
    public int getTamaina() {
    	return botikaZerrenda.size();
    }
    
    public Botika getBotikaIndizez(int pIndizea) {
        if (pIndizea >= 0 && pIndizea < this.getTamaina()) {
            return botikaZerrenda.get(pIndizea);
        }
        return null;
    }
}
