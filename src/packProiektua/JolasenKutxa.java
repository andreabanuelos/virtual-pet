package packProiektua;

import java.util.ArrayList;
import java.util.Iterator;

public class JolasenKutxa {
    private static JolasenKutxa nireKutxa = null;
    private ArrayList<Jolasa> jolasZerrenda;

    private JolasenKutxa() {
        this.jolasZerrenda = new ArrayList<Jolasa>();
        hasieratuJolasak(); 
    }

    private void hasieratuJolasak() {
    	// MAILA 1 (Hasierakoak)
        jolasZerrenda.add(new Jolasa("Ezkutaketa", 15, 1));
        jolasZerrenda.add(new Jolasa("Pala", 10, 1));

        // MAILA 2
        jolasZerrenda.add(new Jolasa("Futbola", 30, 2));
        jolasZerrenda.add(new Jolasa("Eskulanak", 25, 2));

        // MAILA 3
        jolasZerrenda.add(new Jolasa("Saski-Baloia", 45, 3));
        jolasZerrenda.add(new Jolasa("Igeriketa", 40, 3));

        // MAILA 4 (Elitea)
        jolasZerrenda.add(new Jolasa("Bideojokoa", 60, 4));
        jolasZerrenda.add(new Jolasa("Karting-a", 75, 4)); 
    }

    public static JolasenKutxa getKutxa() {
        if (nireKutxa == null) nireKutxa = new JolasenKutxa();
        return nireKutxa;
    }

    public Jolasa getJolasa(String pIzena) {
        Iterator<Jolasa> itr = jolasZerrenda.iterator();
        while (itr.hasNext()) {
            Jolasa j = itr.next();
            if (j.getIzena().equalsIgnoreCase(pIzena)) {
                return j;
            }
        }
        return null;
    }
    
    public void erakutsiJolasak(int pBooMaila) {
        System.out.println("\n=== JOLASEN ZERRENDA ===");
        for (int i = 0; i < jolasZerrenda.size(); i++) {
            Jolasa j = jolasZerrenda.get(i);
            if (pBooMaila >= j.getMailaBeharrezkoa()) {
                System.out.println(i + ". " + j.getIzena() + " (Indarra: " + j.getIndarra() + ")");
            } else {
                System.out.println("X. [BLOKEATUTA] (Beharrezko maila: " + j.getMailaBeharrezkoa() + ")");
            }
        }
        System.out.println(jolasZerrenda.size() + ". Atzera");
    }

    public int getTamaina() {
        return jolasZerrenda.size();
    }

    public Jolasa getJolasaIndizez(int pIndizea) {
        if (pIndizea >= 0 && pIndizea < jolasZerrenda.size()) {
            return jolasZerrenda.get(pIndizea);
        }
        return null;
    }
}
