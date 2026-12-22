package packProiektua;

class HaragiaEtaArraina extends Janaria {
    public HaragiaEtaArraina(String pIzena, int pZenbatBete, int pPrezioa, int pMaila) {
        super(pIzena, pZenbatBete, pPrezioa, pMaila);
    }
    @Override
    public int getOsasunEfektua() { return 10; }
    @Override
    public int getAlaitasunEfektua() { return 8; }
}
