package packProiektua;

class JanariAzkarra extends Janaria {
    public JanariAzkarra(String pIzena, int pZenbatBete, int pPrezioa, int pMaila) {
        super(pIzena, pZenbatBete, pPrezioa, pMaila);
    }
    @Override
    public int getOsasunEfektua() { return -30; }
    @Override
    public int getAlaitasunEfektua() { return 20; }
}
