package agh.po.lab3.symulator;

import agh.po.symulator.SamochodException;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SkrzyniaBiegowTest {

    private Sprzeglo sprzeglo;
    private SkrzyniaBiegow skrzynia;

    @BeforeEach
    void setUp() {
        sprzeglo = new Sprzeglo("Sprzęgło", 10.0, 800.0, "LuK", "Standard");
        skrzynia = new SkrzyniaBiegow("Skrzynia 5-biegowa", 40.0, 3000.0, "Getrag", "5MT", 5, sprzeglo);
    }

    @Test
    void testZmianaBieguBezSprzeglaZablokowana() {
        // Sprzęgło domyślnie jest zwolnione (false)
        assertThrows(SamochodException.class, () -> skrzynia.zwiekszBieg());
        assertEquals(0, skrzynia.getAktBieg(), "Nie powinno dać się wrzucić biegu bez wciśnięcia sprzęgła");
    }

    @Test
    void testZwiekszanieIZmniejszanieBiegowZeSprzeglem() throws SamochodException {
        sprzeglo.wcisnij();

        skrzynia.zwiekszBieg();
        assertEquals(1, skrzynia.getAktBieg());
        assertTrue(skrzynia.getAktPrzelozenie() > 0);

        skrzynia.zwiekszBieg();
        assertEquals(2, skrzynia.getAktBieg());

        skrzynia.zmniejszBieg();
        assertEquals(1, skrzynia.getAktBieg());

        sprzeglo.zwolnij();
    }

    @Test
    void testOgraniczeniaZakresuBiegow() throws SamochodException {
        sprzeglo.wcisnij();

        // Próba redukcji poniżej 0
        assertThrows(SamochodException.class, () -> skrzynia.zmniejszBieg());
        assertEquals(0, skrzynia.getAktBieg(), "Bieg nie może być mniejszy niż 0");

        // Wrzucenie maksymalnego biegu (5) i próba wrzucenia kolejnego
        for (int i = 0; i < 5; i++) {
            skrzynia.zwiekszBieg();
        }
        assertThrows(SamochodException.class, () -> skrzynia.zwiekszBieg());
        assertEquals(5, skrzynia.getAktBieg(), "Bieg nie może przekroczyć maksymalnej liczby biegów");
    }

    @Test
    void testZerujBieg() throws SamochodException {
        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        skrzynia.zwiekszBieg();
        sprzeglo.zwolnij();

        skrzynia.zerujBieg();
        assertEquals(0, skrzynia.getAktBieg());
        assertEquals(0.0, skrzynia.getAktPrzelozenie(), 0.001);
    }
}