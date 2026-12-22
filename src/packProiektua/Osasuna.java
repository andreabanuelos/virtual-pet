package packProiektua;

public class Osasuna {
    private int osasunBarra;

    public Osasuna() {
        this.osasunBarra = 100;
    }

    public void osasunaEguneratu(int pBalioa) {
        this.osasunBarra += pBalioa;

        if (this.osasunBarra > 100) this.osasunBarra = 100;
        if (this.osasunBarra < 0) this.osasunBarra = 0;
        this.inprimatu();
        if (hildaDago()) {
            System.out.println("Boo hil egin da... :(");
        }
    }

    public void botikaErabili(Botika pBotika) {
        System.out.println("Botika erabilia: " + pBotika.getIzena());
        osasunaEguneratu(pBotika.getBalioa());
    }

    public boolean hildaDago() {
        return this.osasunBarra <= 0;
    }
    
    public int getOsasunBarra() {
        return this.osasunBarra;
    }

    public void gehituOsasuna(int pZenbat) {
        this.osasunBarra += pZenbat;
        if (this.osasunBarra > 100) this.osasunBarra = 100;
        if (this.osasunBarra < 0) this.osasunBarra = 0;
    }
	
	public void inprimatu() {
    	System.out.println("Osasun barra: " + this.osasunBarra);
   }

	public void setOsasunBarra(int pOsa) {
		this.osasunBarra = pOsa;
		
	}
}
