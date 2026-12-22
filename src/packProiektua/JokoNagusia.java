package packProiektua;

import java.io.*;
import java.util.Scanner;

public class JokoNagusia {

	public static void main(String[] args) {
    	JokoNagusia programa = new JokoNagusia();
    	programa.partidaBatJolastu();
	}

    public void partidaBatJolastu() {
        Boo nireBoo = Boo.getBoo();
        
        File f = new File("partida.txt");
        if (f.exists()) {
            try (Scanner sc = new Scanner(f)) {
            	// JokoNagusia barruan, kargatzeko zatia:
            	if (sc.hasNextLine()) {
            	    String lerroa = sc.nextLine();
            	    String[] zatiak = lerroa.split(";");
            	    nireBoo.kargatuDatuak(
            	        Integer.parseInt(zatiak[0]), // maila
            	        Integer.parseInt(zatiak[1]), // txanponak
            	        Integer.parseInt(zatiak[2]), // esperientzia
            	        Integer.parseInt(zatiak[3]), // janaria (elikadura)
            	        Integer.parseInt(zatiak[4]), // osasuna
            	        Integer.parseInt(zatiak[5]), // alaitasuna
            	        Integer.parseInt(zatiak[6]), // loa
            	        System.currentTimeMillis()    // denbora
            	    );
            	}
            } catch (Exception e) {
                System.out.println("Errorea kargatzean.");
            }
        }

        Teklatua teklatua = Teklatua.getTeklatua();
        boolean irten = false;

        while (!irten) {
            nireBoo.eguneratuEgoeraDenborarekin();
            if (nireBoo.hildaDago()) {
                jokoaAmaituBooHilDelako();
                return;
            }

            System.out.println("\n======= BOO MENUAREKIN INTERAKTIBOA =======");
            System.out.println("1. JANARIA EMAN");
            System.out.println("2. JOLASTU");
            System.out.println("3. LO EGIN");
            System.out.println("4. BOTIKA");
            System.out.println("5. DENDA (Maila: " + nireBoo.getMaila() + ")");
            System.out.println("6. EGOERA IKUSI");
            System.out.println("0. GORDE ETA IRTEN");
            System.out.println("===========================================");

            int botoia = teklatua.irakurriOkerrakKudeatuz("Hautatu botoi bat", 0, 6);

            switch (botoia) {
                case 1: janariaKudeatu(); break;
                case 2: jolasakKudeatu(); break;
                case 3: loaKudeatu(); break;
                case 4: botikaKudeatu(); break;
                case 5: dendaKudeatu(); break;
                case 6: inprimatuEgoera(nireBoo); break;
                case 0: irten = true; partidaAmaitu(); break;
            }
        }
    }

    private void jolasakKudeatu() {
        JolasenKutxa kutxa = JolasenKutxa.getKutxa();
        Boo boo = Boo.getBoo();
        
        kutxa.erakutsiJolasak(boo.getMaila()); 
        
        int aukera = Teklatua.getTeklatua().irakurriOkerrakKudeatuz(
            "Hautatu jolasa (edo " + kutxa.getTamaina() + " atzera joateko)", 0, kutxa.getTamaina());
        
        if (aukera < kutxa.getTamaina()) {
            Jolasa j = kutxa.getJolasaIndizez(aukera);
            if (boo.getMaila() >= j.getMailaBeharrezkoa()) {
                boo.jolastu(j);
                System.out.println("Ondo pasatu duzu " + j.getIzena() + "rekin!");
            } else {
                System.out.println("Oraindik ez duzu maila nahikorik jolaserako!");
            }
        }
    }

    private void dendaKudeatu() {
        Denda denda = Denda.getDenda();
        Boo boo = Boo.getBoo();
        denda.erakutsiKatalogoa(boo.getMaila());
        int erosketa = Teklatua.getTeklatua().irakurriOkerrakKudeatuz("Hautatu (99 irteteko)", 0, 99);
        if (erosketa != 99) denda.erosi(erosketa, boo);
    }

    private void janariaKudeatu() {
        Hozkailua hozkailua = Hozkailua.getHozkailua();
        hozkailua.erakutsiHozkailukoJanaria();
        if (hozkailua.getTamaina() > 0) {
            int aukera = Teklatua.getTeklatua().irakurriOkerrakKudeatuz(
                "Zein janari?", 0, hozkailua.getTamaina() - 1);
            Boo.getBoo().jan(hozkailua.aukeratuJanaria(aukera));
        }
    }
    
    private void botikaKudeatu() {
        BotikaKutxa kutxa = BotikaKutxa.getKutxa();
        Boo boo = Boo.getBoo();

        kutxa.erakutsiBotikak();

        if (kutxa.getTamaina() > 0) {
            int aukera = Teklatua.getTeklatua().irakurriOkerrakKudeatuz(
                "Hautatu botika (edo " + kutxa.getTamaina() + " atzera joateko)", 0, kutxa.getTamaina());

            if (aukera < kutxa.getTamaina()) {
                Botika b = kutxa.getBotikaIndizez(aukera);
                
                boo.botikaErabili(b);
                System.out.println("Boo sendatu egin da " + b.getIzena() + "rekin!");
            }
        } else {
            System.out.println("Botika kutxa hutsik dago!");
        }
    }
    
    private void loaKudeatu() {
        Boo boo = Boo.getBoo();
        int orduak = Teklatua.getTeklatua().irakurriOkerrakKudeatuz(
            "Zenbat ordu lo egingo du Boo-k? (1-8)", 1, 8);
        boo.loEgin(orduak);
        
        System.out.println("Boo " + orduak + " orduz egon da lo.");
    }

    // EGOERA ZENBAKIEKIN
    private void inprimatuEgoera(Boo pBoo) {
        System.out.println("\n--- BOOREN EGOERA ---");
        System.out.println("Maila: " + pBoo.getMaila());
        System.out.println("Txanponak: " + pBoo.getTxanponak());
        System.out.println("Janaria: " + pBoo.getJanariBarra() + "/100");
        System.out.println("Alaitasuna: " + pBoo.getAlaitasunBarra() + "/100");
        System.out.println("Osasuna: " + pBoo.getOsasunBarra() + "/100");
        System.out.println("Loa: " + pBoo.getLoBarra() + "/100");
    }

    private void jokoaAmaituBooHilDelako() {
        System.out.println("\nBoo hil egin da... :( JOKOA AMAITU DA.");
        new File("partida.txt").delete(); // hurrengo partida hutsetik hasteko
    }

    public void partidaAmaitu() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("partida.txt"))) {
            pw.println(Boo.getBoo().lortuDatuakGordetzeko());
            System.out.println("Partida gordeta. Agur!");
        } catch (IOException e) {
            System.out.println("Ezin izan da gorde.");
        }
        System.exit(0);
    }
}
