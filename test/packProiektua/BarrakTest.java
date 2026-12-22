package packProiektua;

import static org.junit.Assert.*;

import org.junit.Test;

/** Osasuna, Loa eta Alaitasuna barren probak (kasu arruntak eta muga kasuak). */
public class BarrakTest {

    @Test
    public void osasunaEzDa100GainditzenEtaEzDa0TikJaisten() {
        Osasuna o = new Osasuna();
        o.gehituOsasuna(50);
        assertEquals(100, o.getOsasunBarra());
        o.gehituOsasuna(-500);
        assertEquals(0, o.getOsasunBarra());
        assertTrue(o.hildaDago());
    }

    @Test
    public void botikakOsasunaIgotzenDu() {
        Osasuna o = new Osasuna();
        o.setOsasunBarra(30);
        o.botikaErabili(new Botika("Jarabea", 20));
        assertEquals(50, o.getOsasunBarra());
    }

    @Test
    public void loOrduenAraberaBarraIgotzenDa() {
        Loa l = new Loa();
        l.setLoBarra(0);
        l.loEgin(2);
        assertEquals(25, l.getLoBarra());
        l.loEgin(5);
        assertEquals(75, l.getLoBarra());
        l.loEgin(8);
        assertEquals(100, l.getLoBarra());
    }

    @Test
    public void loBarraEzDa0TikJaisten() {
        Loa l = new Loa();
        l.gehituLoa(-1000);
        assertEquals(0, l.getLoBarra());
    }

    @Test
    public void jolasBeraErrepikatzeanErdiaBakarrikIgotzenDa() {
        Alaitasuna a = new Alaitasuna();
        a.setAlaitasunBarra(0);
        Jolasa futbola = new Jolasa("Futbola", 30, 2);
        a.jolastu(futbola);
        assertEquals(30, a.getAlaitasunBarra());
        a.jolastu(futbola);
        assertEquals(45, a.getAlaitasunBarra());
    }

    @Test
    public void alaitasunaEzDa100Gainditzen() {
        Alaitasuna a = new Alaitasuna();
        a.jolastu(new Jolasa("Karting-a", 75, 4));
        assertEquals(100, a.getAlaitasunBarra());
    }
}
