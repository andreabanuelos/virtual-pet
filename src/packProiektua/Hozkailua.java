package packProiektua;

import java.util.ArrayList;
import java.util.Iterator;

public class Hozkailua {
	private static Hozkailua nireHozkailua = null;
	private ArrayList<Janaria> janariak;
	
	
	private Hozkailua() {
		this.janariak = new ArrayList<Janaria>();
		hasieratuJanaria();
	}
	
	public static Hozkailua getHozkailua() {
		if (nireHozkailua == null) nireHozkailua = new Hozkailua();
		return nireHozkailua;
	}
	
	private Iterator<Janaria> getIteradorea(){
		return this.janariak.iterator();
	}
	
	public void janariaSartu(Janaria pJanaria) {
		this.janariak.add(pJanaria);
	}
	
	public void janariaKendu(Janaria pJanaria) {
		this.janariak.remove(pJanaria);
	}
	
	private void hasieratuJanaria() {
        
        // FRUTA ETA BARAZKIA
        janariak.add(new FrutaEtaBarazkia("Banana", 8, 5, 1));
        janariak.add(new FrutaEtaBarazkia("Azalorea", 11, 4, 1));
        janariak.add(new FrutaEtaBarazkia("Sagarra", 9, 5, 1));

        // JANARI AZKARRA
        janariak.add(new JanariAzkarra("Hanburgesa", 7, 15, 2));
        janariak.add(new JanariAzkarra("Patata Frijituak", 4, 10, 1));
        janariak.add(new JanariAzkarra("Pedrata", 9, 12, 2));

        // EDARIA
        janariak.add(new Edaria("Ura", 5, 2, 1));
        janariak.add(new Edaria("Colacao", 5, 8, 1));
        janariak.add(new Edaria("Zukua", 8, 6, 1));

        // GOZOKIA
        janariak.add(new Gozokia("Txokolatea", 4, 10, 1));
        janariak.add(new Gozokia("Izozkia", 6, 12, 2));

        // HARAGIA ETA ARRAINA
        janariak.add(new HaragiaEtaArraina("Legatza", 9, 18, 3));
        janariak.add(new HaragiaEtaArraina("Txuleta", 7, 20, 4));
        janariak.add(new HaragiaEtaArraina("Sushi", 10, 25, 4));
    }
	
	public boolean janariaHozkailuanDago(Janaria pJanaria) {
		Iterator<Janaria> itr = getIteradorea();
		boolean aurkitua = false;
		while(itr.hasNext() && !aurkitua) {
			Janaria jan = itr.next();
			if (pJanaria.berdinakDira(jan)) {
				aurkitua = true;
			}
		}
		return aurkitua;
	}
	
	public void erakutsiHozkailukoJanaria() {
        if (janariak.isEmpty()) {
            System.out.println("Hozkailua hutsik dago. Joan zaitez janaria erostera!");
            return;
        }
        System.out.println("=== HOZKAILUKO JANARIA ===");
        for (int i = 0; i < janariak.size(); i++) {
            Janaria j = janariak.get(i);
            System.out.println(i + ". [" + j.getClass().getSimpleName() + "] " + j.getIzena() + 
                               " (Bete: " + j.getZenbatBete() + 
                               ", Osasuna: " + j.getOsasunEfektua() + 
                               ", Alaitasuna: " + j.getAlaitasunEfektua() + ")");
        }
    }

    public Janaria aukeratuJanaria(int aukeraketaIndizea) {
        if (aukeraketaIndizea >= 0 && aukeraketaIndizea < janariak.size()) {
            return janariak.get(aukeraketaIndizea);
        }
        return null;
    }

    public int getTamaina() {
        return janariak.size();
    }
}
