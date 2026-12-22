package packProiektua;

class Gozokia extends Janaria {
    public Gozokia(String pIzena, int pZenbatBete, int pPrezioa, int pMaila) {
        super(pIzena, pZenbatBete, pPrezioa, pMaila);
    }
    @Override
    public int getOsasunEfektua() { return -5; }
    @Override
    public int getAlaitasunEfektua() { return 12; }
}
