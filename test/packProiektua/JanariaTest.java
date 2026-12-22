package packProiektua;

import static org.junit.Assert.*;

import org.junit.Test;

/** Janari motak, Elikadura, Hozkailua eta Denda. */
public class JanariaTest {

    @Test
    public void janariMotaBakoitzakBereEfektuakDitu() {
        Janaria gozokia = new Gozokia("Txokolatea", 4, 10, 1);
        assertEquals(-5, gozokia.getOsasunEfektua());
        assertEquals(12, gozokia.getAlaitasunEfektua());
    }

    @Test
    public void izenBerekoJanariakBerdinakDira() {
        Janaria a = new FrutaEtaBarazkia("Sagarra", 9, 5, 1);
        Janaria b = new FrutaEtaBarazkia("Sagarra", 10, 5, 1);
        assertTrue(a.berdinakDira(b));
        assertFalse(a.berdinakDira(new Edaria("Ura", 5, 2, 1)));
        assertFalse(a.berdinakDira(null));
    }

    @Test
    public void jateakBarraIgoEtaJanariaHozkailututikKentzenDu() {
        Osasuna o = new Osasuna();
        Alaitasuna al = new Alaitasuna();
        Elikadura e = new Elikadura(al, o);
        Janaria gozokia = new Gozokia("ProbaGozokia", 10, 1, 1);
        Hozkailua h = Hozkailua.getHozkailua();
        h.janariaSartu(gozokia);
        int tamaina = h.getTamaina();

        e.jan(gozokia);

        assertEquals(60, e.getJanariBarra());              // 50 + 10
        assertEquals(95, o.getOsasunBarra());              // 100 - 5
        assertEquals(62, al.getAlaitasunBarra());          // 50 + 12
        assertEquals(tamaina - 1, h.getTamaina());
        assertFalse(h.janariaHozkailuanDago(gozokia));
    }

    @Test
    public void betetaDagoeneanEzDuJaten() {
        Elikadura e = new Elikadura(new Alaitasuna(), new Osasuna());
        e.setJanariBarra(100);
        Janaria ura = new Edaria("ProbaUra", 5, 1, 1);
        Hozkailua.getHozkailua().janariaSartu(ura);
        e.jan(ura);
        assertEquals(100, e.getJanariBarra());
        assertTrue(Hozkailua.getHozkailua().janariaHozkailuanDago(ura));
        Hozkailua.getHozkailua().janariaKendu(ura);
    }

    @Test
    public void dirurikGabeEzDaErosten() {
        Boo boo = Boo.getBoo();
        boo.kargatuDatuak(1, 0, 0, 50, 100, 50, 100, System.currentTimeMillis());
        int tamaina = Hozkailua.getHozkailua().getTamaina();
        Denda.getDenda().erosi(0, boo); // Sagarra, 5 txanpon
        assertEquals(0, boo.getTxanponak());
        assertEquals(tamaina, Hozkailua.getHozkailua().getTamaina());
    }

    @Test
    public void mailaNahikoGabeEzDaErosten() {
        Boo boo = Boo.getBoo();
        boo.kargatuDatuak(1, 1000, 0, 50, 100, 50, 100, System.currentTimeMillis());
        Denda.getDenda().erosi(9, boo); // Sushi, 4. maila
        assertEquals(1000, boo.getTxanponak());
    }

    @Test
    public void erosketaZuzenaHozkailuraDoa() {
        Boo boo = Boo.getBoo();
        boo.kargatuDatuak(1, 50, 0, 50, 100, 50, 100, System.currentTimeMillis());
        int tamaina = Hozkailua.getHozkailua().getTamaina();
        Denda.getDenda().erosi(0, boo); // Sagarra, 5 txanpon
        assertEquals(45, boo.getTxanponak());
        assertEquals(tamaina + 1, Hozkailua.getHozkailua().getTamaina());
    }
}
