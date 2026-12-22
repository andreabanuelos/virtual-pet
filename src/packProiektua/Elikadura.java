package packProiektua;

public class Elikadura {
    private int janariBarra;
    private Hozkailua nireHozkailua;
    private Alaitasuna alaitasuna;
    private Osasuna osasuna;

    public Elikadura(Alaitasuna pAlaitasuna, Osasuna pOsasuna) {
        this.janariBarra = 50;
        this.nireHozkailua = Hozkailua.getHozkailua();
        this.alaitasuna = pAlaitasuna;
        this.osasuna = pOsasuna;
    }

    public void jan(Janaria pJanaria) {
        if (beteta()) {
            System.out.println("Beteta nago!");
            return;
        }

        this.janariBarra += pJanaria.getZenbatBete();
        if (this.janariBarra > 100) this.janariBarra = 100;

        int osasunBonus = pJanaria.getOsasunEfektua();
        int alaiBonus = pJanaria.getAlaitasunEfektua();

        this.osasuna.gehituOsasuna(osasunBonus);
        this.alaitasuna.gehituAlaitasuna(alaiBonus);

        System.out.println("Jan duzu: " + pJanaria.getIzena());
        System.out.println("Osasuna: " + (osasunBonus >= 0 ? "+" : "") + osasunBonus);
        System.out.println("Alaitasuna: " + (alaiBonus >= 0 ? "+" : "") + alaiBonus);

        Hozkailua.getHozkailua().janariaKendu(pJanaria);
    }

    private void aplikatuEfektua(String pEfektua) {
        if (pEfektua.equals("Alaitasuna")) {
            alaitasuna.gehituAlaitasuna(10);
        } else if (pEfektua.equals("Osasuna")) {
            osasuna.gehituOsasuna(10);
        }
    }

    public boolean beteta() {
        return this.janariBarra >= 100;
    }
    
    public void inprimatu() {
    	System.out.println("Janari barra: " + this.janariBarra);
   }
    
    public int getJanariBarra() {
    	return this.janariBarra;
    }

	public void setJanariBarra(int pJan) {
		this.janariBarra = pJan;
		
	}

	public void gehituJanariBarra(int pJan) {
		this.janariBarra += pJan;
		if (this.janariBarra > 100) this.janariBarra = 100;
		if (this.janariBarra < 0) this.janariBarra = 0;
		
	}
}
