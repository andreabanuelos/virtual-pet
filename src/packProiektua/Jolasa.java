package packProiektua;

public class Jolasa {
    private String izena;
    private int indarra;
    private int mailaBeharrezkoa;

    public Jolasa(String pIzena, int pIndarra, int pMaila) {
        this.izena = pIzena;
        this.indarra = pIndarra;
        this.mailaBeharrezkoa = pMaila;
    }

    public String getIzena() { 
    	return izena; 
    	}
    public int getIndarra() { 
    	return indarra; 
    	}
    public int getMailaBeharrezkoa() { return mailaBeharrezkoa; }
}
