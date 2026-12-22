package packProiektua;

public class Alaitasuna {
    private int alaitasunBarra;
    private String aurrekoJolasaIzena;

    public Alaitasuna() {
        this.alaitasunBarra = 50;
        this.aurrekoJolasaIzena = "";
    }

    public void jolastu(Jolasa pJolasa) {
        int bonus = pJolasa.getIndarra();

        if (aurrekoJolasaIzena.equals(pJolasa.getIzena())) {
            this.alaitasunBarra += (bonus / 2);
        } else {
            this.alaitasunBarra += bonus;
        }

        if (this.alaitasunBarra > 100) this.alaitasunBarra = 100;
        
        this.aurrekoJolasaIzena = pJolasa.getIzena();
        System.out.println("Jolastuta: " + pJolasa.getIzena());
        this.inprimatu();
    }

    public int getAlaitasunBarra() { 
    	return alaitasunBarra; 
    	}

	public void gehituAlaitasuna(int pZenbat) {
		this.alaitasunBarra += pZenbat;
		if (this.alaitasunBarra > 100) this.alaitasunBarra = 100;
		if (this.alaitasunBarra < 0) this.alaitasunBarra = 0;
	}
	
	public void inprimatu() {
    	System.out.println("Alaitasun barra: " + this.alaitasunBarra);
   }

	public void setAlaitasunBarra(int pAlai) {
		this.alaitasunBarra = pAlai;
		
	}
}
