package packProiektua;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class BooTest {

    private Boo boo;

    @Before
    public void setUp() {
        boo = Boo.getBoo();
        // maila, txanponak, XP, janaria, osasuna, alaitasuna, loa, denbora
        boo.kargatuDatuak(1, 50, 0, 50, 100, 50, 100, System.currentTimeMillis());
    }

    @Test
    public void singletonaInstantziaBakarraDa() {
        assertSame(Boo.getBoo(), Boo.getBoo());
    }

    @Test
    public void esperientziaNahikoarekinMailaIgotzenDa() {
        boo.irabaziEsperientzia(60);
        assertEquals(1, boo.getMaila());
        boo.irabaziEsperientzia(40);
        assertEquals(2, boo.getMaila());
    }

    @Test
    public void mailaEzDaMaximoaGainditzen() {
        for (int i = 0; i < 20; i++) {
            boo.irabaziEsperientzia(100);
        }
        assertEquals(Boo.MAILA_MAXIMOA, boo.getMaila());
    }

    @Test
    public void txanponakGehituEtaGastatu() {
        boo.gehituTxanponak(25);
        assertEquals(75, boo.getTxanponak());
        assertTrue(boo.erosiAhalDu(75));
        assertFalse(boo.erosiAhalDu(76));
        boo.gastatuTxanponak(70);
        assertEquals(5, boo.getTxanponak());
    }

    @Test
    public void jolasteakTxanponakEtaAlaitasunaEmatenDitu() {
        boo.jolastu(new Jolasa("Proba", 20, 1));
        assertEquals(60, boo.getTxanponak());      // 50 + 20/2
        assertEquals(70, boo.getAlaitasunBarra()); // 50 + 20
    }

    @Test
    public void gordetakoDatuakKargatuDaitezke() {
        boo.kargatuDatuak(3, 120, 40, 70, 90, 60, 30, 0L);
        String[] zatiak = boo.lortuDatuakGordetzeko().split(";");
        assertEquals(8, zatiak.length);
        assertEquals("3", zatiak[0]);
        assertEquals("120", zatiak[1]);
        assertEquals("40", zatiak[2]);
        assertEquals("70", zatiak[3]);
        assertEquals("90", zatiak[4]);
        assertEquals("60", zatiak[5]);
        assertEquals("30", zatiak[6]);
    }

    @Test
    public void osasunikGabeBooHilDa() {
        assertFalse(boo.hildaDago());
        boo.sendatu(-100);
        assertTrue(boo.hildaDago());
    }
}
