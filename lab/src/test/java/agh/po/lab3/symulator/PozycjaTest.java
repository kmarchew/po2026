package agh.po.lab3.symulator;

import agh.po.symulator.Pozycja;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PozycjaTest {
    private Pozycja pozycja;

    @BeforeEach
    void setUp() {
        pozycja = new Pozycja(0.0, 0.0);
    }

    @Test
    void testAktualizujPozycje() {
        pozycja.aktualizujPozycje(10.5, -4.0);
        assertEquals(10.5, pozycja.getX(), 0.001);
        assertEquals(-4.0, pozycja.getY(), 0.001);
    }

    @Test
    void testPrzemiescCzesciowyDystans() {
        // Cel w odległości 100 jednostek po osi X (trójkąt egipski 3-4-5 -> 60, 80, 100)
        Pozycja cel = new Pozycja(60.0, 80.0);
        // Prędkość V = 25, czas dt = 2 -> dystans = 50 (połowa drogi)
        pozycja.przemiesc(cel, 25.0, 2.0);

        assertEquals(30.0, pozycja.getX(), 0.001);
        assertEquals(40.0, pozycja.getY(), 0.001);
    }

    @Test
    void testPrzemiescNiePrzekraczaCelu() {
        Pozycja cel = new Pozycja(10.0, 10.0);
        // Bardzo duża prędkość i czas - obiekt powinien zatrzymać się dokładnie na celu
        pozycja.przemiesc(cel, 500.0, 10.0);

        assertEquals(10.0, pozycja.getX(), 0.001);
        assertEquals(10.0, pozycja.getY(), 0.001);
    }

    @Test
    void testPrzemiescZerowaPredkoscLubCzas() {
        Pozycja cel = new Pozycja(50.0, 50.0);

        pozycja.przemiesc(cel, 0.0, 5.0);
        assertEquals(0.0, pozycja.getX(), 0.001);
        assertEquals(0.0, pozycja.getY(), 0.001);

        pozycja.przemiesc(cel, 50.0, 0.0);
        assertEquals(0.0, pozycja.getX(), 0.001);
        assertEquals(0.0, pozycja.getY(), 0.001);
    }

    @Test
    void testRownaZTolerancja() {
        Pozycja p1 = new Pozycja(10.0, 20.0);
        Pozycja p2 = new Pozycja(10.0005, 19.9996);
        Pozycja p3 = new Pozycja(10.5, 20.0);

        assertTrue(p1.rowna(p2));
        assertFalse(p1.rowna(p3));
        assertFalse(p1.rowna(null));
    }
}
