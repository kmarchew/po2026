package agh.po.lab3.symulator;

import agh.po.symulator.Silnik;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SilnikTest {

    private Silnik silnik;

    @BeforeEach
    void setUp() {
        silnik = new Silnik("Silnik 2.0", 150.0, 12000.0, "VW", "TDI", 4500);
    }

    @Test
    void testStanPoczatkowyIUruchomienie() {
        assertEquals(0, silnik.getObroty(), "Nowy silnik powinien mieć 0 obrotów");

        silnik.uruchom();
        assertEquals(800, silnik.getObroty(), "Po uruchomieniu silnik powinien mieć obroty biegu jałowego");
    }

    @Test
    void testZatrzymanieSilnika() {
        silnik.uruchom();
        silnik.zwiekszObroty();
        silnik.zatrzymaj();

        assertEquals(0, silnik.getObroty(), "Zatrzymany silnik powinien mieć 0 obrotów");
    }

    @Test
    void testZwiekszanieObrotowNiePrzekraczaMax() {
        // Próba zwiększenia obrotów na wyłączonym silniku
        silnik.zwiekszObroty();
        assertEquals(0, silnik.getObroty());

        silnik.uruchom();
        // Wielokrotne zwiększanie obrotów powyżej maxObroty (4500)
        for (int i = 0; i < 20; i++) {
            silnik.zwiekszObroty();
        }
        assertEquals(4500, silnik.getObroty(), "Obroty nie mogą przekroczyć maxObroty");
    }

    @Test
    void testZmniejszanieObrotowNieSpadaPonizejJalowych() {
        silnik.uruchom();
        silnik.zwiekszObroty(); // 1300
        silnik.zmniejszObroty(); // 800
        silnik.zmniejszObroty(); // Próba zejścia poniżej 800

        assertEquals(800, silnik.getObroty(), "Włączony silnik nie powinien spaść poniżej obrotów biegu jałowego");
    }
}
