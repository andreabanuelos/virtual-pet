package packProiektua;

class FrutaEtaBarazkia extends Janaria {
    public FrutaEtaBarazkia(String pIzena, int pZenbatBete, int pPrezioa, int pMaila) {
        super(pIzena, pZenbatBete, pPrezioa, pMaila);
    }
    @Override
    public int getOsasunEfektua() { return 15; }
    @Override
    public int getAlaitasunEfektua() { return -5; }
}
