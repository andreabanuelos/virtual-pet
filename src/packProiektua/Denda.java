package packProiektua;

import java.util.ArrayList;

public class Denda {
    private static Denda nireDenda = null;
    private ArrayList<Janaria> janariGuztiak;

    private Denda() {
    	this.janariGuztiak = new ArrayList<Janaria>();
    	// MAILA 1
    	janariGuztiak.add(new FrutaEtaBarazkia("Sagarra", 10, 5, 1));
    	janariGuztiak.add(new Edaria("Ura", 5, 2, 1));
    	janariGuztiak.add(new Gozokia("Piruleta", 5, 3, 1));

        // MAILA 2
    	janariGuztiak.add(new JanariAzkarra("Kebab", 20, 12, 2));
    	janariGuztiak.add(new HaragiaEtaArraina("Oilaskoa", 25, 15, 2));
    	janariGuztiak.add(new FrutaEtaBarazkia("Brokolia", 15, 8, 2));

        // MAILA 3
    	janariGuztiak.add(new JanariAzkarra("Pizza", 25, 20, 3));
    	janariGuztiak.add(new Edaria("Batidoa", 15, 10, 3));
    	janariGuztiak.add(new HaragiaEtaArraina("Bakailaoa", 30, 22, 3));

        // MAILA 4
    	janariGuztiak.add(new HaragiaEtaArraina("Sushi", 35, 30, 4));
    	janariGuztiak.add(new Gozokia("Tarta", 40, 25, 4));
    }

    public static Denda getDenda() {
        if (nireDenda == null) nireDenda = new Denda();
        return nireDenda;
    }

    public void erakutsiKatalogoa(int pBooMaila) {
        System.out.println("\n--- DENDA (Zure maila: " + pBooMaila + ") ---");
        for (int i = 0; i < janariGuztiak.size(); i++) {
            Janaria j = janariGuztiak.get(i);
            if (pBooMaila >= j.getMailaBeharrezkoa()) {
                System.out.println(i + ". [DESBLOKEATUTA] " + j.getIzena() + " - Prezioa: " + j.getPrezioa());
            } else {
                System.out.println("X. [BLOKEATUTA] (Beharrezko maila: " + j.getMailaBeharrezkoa() + ")");
            }
        }
    }

    public void erosi(int pIndizea, Boo pBoo) {
    	if (pIndizea < 0 || pIndizea >= janariGuztiak.size()) return;
    	
        Janaria aukeratua = janariGuztiak.get(pIndizea);
        
        if (pBoo.getMaila() < aukeratua.getMailaBeharrezkoa()) {
            System.out.println("Oraindik ez duzu maila nahikorik!");
        } else if (pBoo.erosiAhalDu(aukeratua.getPrezioa())) {
        	    pBoo.gastatuTxanponak(aukeratua.getPrezioa());
        	    Hozkailua.getHozkailua().janariaSartu(aukeratua);
        	    System.out.println("Erosketa burututa!");
        	} else {
        	    System.out.println("Ez duzu diru nahikorik!");
        	}
    }
}
