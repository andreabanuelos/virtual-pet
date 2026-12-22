package packProiektua;

public class Loa {
    private int loBarra;

    public Loa() {
        this.loBarra = 100;
    }

    public void loEgin(int pOrduak) {
        if (pOrduak <= 0) {
            System.out.println("Ez duzu lorik egin!");
        } else if (pOrduak < 4) {
            this.loBarra += 25;
        } else if (pOrduak >= 4 && pOrduak < 6) {
        	this.loBarra += 50;
        } else if (pOrduak >= 6 && pOrduak < 8) {
        	this.loBarra += 75;
        } else {
        	this.loBarra = 100;
            System.out.println("Bapo egin duzu lo!");
        }

        if (this.loBarra > 100) this.loBarra = 100;
        this.inprimatu();
    }
    
    public int getLoBarra() {
        return this.loBarra;
    }
    
    public void inprimatu() {
    	System.out.println("Lo barra: " + this.loBarra);
   }

	public void setLoBarra(int pLo) {
		this.loBarra = pLo;
		
	}
	
	public void gehituLoa(int pLo) {
		this.loBarra += pLo;
		if (this.loBarra > 100) this.loBarra = 100;
		if (this.loBarra < 0) this.loBarra = 0;
	}
}
