package packProiektua;

public class Boo {
    private static Boo nireBoo = null;

    private Elikadura elikadura;
    private Loa loa;
    private Osasuna osasuna;
    private Alaitasuna alaitasuna;

    private int maila;
    private int esperientzia;
    private int txanponak;
    private long azkenEguneraketa;

    private Boo() {
        this.alaitasuna = new Alaitasuna();
        this.osasuna = new Osasuna();
        this.elikadura = new Elikadura(this.alaitasuna, this.osasuna);
        this.loa = new Loa();
        
        this.maila = 1;
        this.esperientzia = 0;
        this.txanponak = 50;
        this.azkenEguneraketa = System.currentTimeMillis();
    }

    public static Boo getBoo() {
        if (nireBoo == null) {
            nireBoo = new Boo();
        }
        return nireBoo;
    }

    //DENBORA
    public void eguneratuEgoeraDenborarekin() {
        long orain = System.currentTimeMillis();
        long pasatakoSegundoak = (orain - this.azkenEguneraketa) / 1000;

        if (pasatakoSegundoak >= 600) { // 10 minutuero
            int galdu = (int) (pasatakoSegundoak / 600);
            
            this.elikadura.gehituJanariBarra(-galdu); 
            this.alaitasuna.gehituAlaitasuna(-galdu);
            this.loa.gehituLoa(-galdu);
            this.osasuna.gehituOsasuna(-galdu);
            this.azkenEguneraketa = orain;
            
            System.out.println("\n[!] " + galdu + " puntu galdu dituzu denbora pasatzeagatik.");
        }
    }

    //MAILAK ETA TXANPONAK
    public static final int MAILA_MAXIMOA = 4;

    public void irabaziEsperientzia(int pZenbat) {
        this.esperientzia += pZenbat;
        System.out.println("+" + pZenbat + " XP lortu dituzu.");
        if (this.esperientzia >= 100 && this.maila < MAILA_MAXIMOA) {
            this.maila++;
            this.esperientzia = 0;
            System.out.println("ZORIONAK! " + this.maila + " mailara igo zara!");
            System.out.println("Elementu berriak desblokeatu dituzu dendan!");
        }
    }

    public void gehituTxanponak(int pZenbat) {
        this.txanponak += pZenbat;
    }

    public boolean txanponakNahikoak(int pZenbat) {
        return this.txanponak >= pZenbat;
    }

    public void gastatuTxanponak(int pZenbat) {
        this.txanponak -= pZenbat;
    }

    public String lortuDatuakGordetzeko() {
        // 0:maila, 1:txanponak, 2:esperientzia, 3:janaria, 4:osasuna, 5:alaitasuna, 6:loa, 7:denbora
        return String.format("%d;%d;%d;%d;%d;%d;%d;%d", 
            this.maila,             // 0
            this.txanponak,         // 1
            this.esperientzia,      // 2
            this.getJanariBarra(),  // 3
            this.getOsasunBarra(),  // 4
            this.getAlaitasunBarra(),// 5
            this.getLoBarra(),      // 6
            this.azkenEguneraketa); // 7
    }

    public void kargatuDatuak(int pMaila, int pTxanponak, int pExp, int pJan, int pOsa, int pAlai, int pLo, long pDenbora) {
        this.maila = pMaila;
        this.txanponak = pTxanponak;
        this.esperientzia = pExp;
        this.elikadura.setJanariBarra(pJan);
        this.osasuna.setOsasunBarra(pOsa);
        this.alaitasuna.setAlaitasunBarra(pAlai);
        this.loa.setLoBarra(pLo);
        this.azkenEguneraketa = pDenbora;
    }

    public void jan(Janaria pJanaria) {
        this.elikadura.jan(pJanaria);
        this.irabaziEsperientzia(5);
    }

    public void jolastu(Jolasa pJolasa) {
        this.alaitasuna.jolastu(pJolasa);
        this.gehituTxanponak(pJolasa.getIndarra() / 2);
        this.irabaziEsperientzia(10);
    }
    
    public void sendatu(int pZenbat) {
        this.osasuna.gehituOsasuna(pZenbat);
    }
    
    public void botikaErabili(Botika pBotika) { this.osasuna.botikaErabili(pBotika); }
    
    public void loEgin(int pOrduak) { this.loa.loEgin(pOrduak); }

    public void inprimatuEgoera() {
        System.out.println("\n--- BOOREN EGOERA ---");
        System.out.println("Maila: " + this.maila + " | Txanponak: " + this.txanponak);
        this.elikadura.inprimatu(); 
        this.osasuna.inprimatu();
        this.alaitasuna.inprimatu();
        this.loa.inprimatu();
    }

    public boolean erosiAhalDu(int pPrezioa) {
        return this.txanponak >= pPrezioa;
    }

	public int getMaila() {return this.maila;}

	public boolean hildaDago() {
	    return this.osasuna.hildaDago();
	}
	
	public int getJanariBarra() {
	    return this.elikadura.getJanariBarra();
	}
	public int getAlaitasunBarra() {
	    return this.alaitasuna.getAlaitasunBarra();
	}

	public int getOsasunBarra() {
	    return this.osasuna.getOsasunBarra();
	}

	public int getLoBarra() {
	    return this.loa.getLoBarra();
	}
    public int getTxanponak(){
    	return this.txanponak;
    }
}
