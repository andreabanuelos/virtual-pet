package packProiektua;

import java.io.Serializable;

public abstract class Janaria implements Serializable {
    private String izena;
    private int zenbatBete;
    private int prezioa;
    private int mailaBeharrezkoa;

    public Janaria(String pIzena, int pZenbatBete, int pPrezioa, int pMaila) {
        this.izena = pIzena;
        this.zenbatBete = pZenbatBete;
        this.prezioa = pPrezioa;
        this.mailaBeharrezkoa = pMaila;
    }

    public abstract int getOsasunEfektua();
    public abstract int getAlaitasunEfektua();
    public String getIzena() { return izena; }
    public int getZenbatBete() { return zenbatBete; }
    public int getPrezioa() { return prezioa; }
    public int getMailaBeharrezkoa() { return mailaBeharrezkoa; }

    public boolean berdinakDira(Janaria pJanaria) {
        if (pJanaria == null) return false;
        return this.izena.equals(pJanaria.izena);
    }
}
