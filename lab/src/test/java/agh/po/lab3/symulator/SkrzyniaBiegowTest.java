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
    void testZmianaBieguBezSprzeglaZablokowana() throws SamochodException {
        // Sprzęgło domyślnie jest zwolnione (false)
        skrzynia.zwiekszBieg();
        assertEquals(0, skrzynia.getAktBieg(), "Nie powinno dać się wrzucić biegu bez wciśnięcia sprzęgła");
    }

    @Test
    void testZwiekszanieIZmniejszanieBiegowZeSprzeglem() {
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
    void testOgraniczeniaZakresuBiegow() {
        sprzeglo.wcisnij();

        // Próba redukcji poniżej 0
        skrzynia.zmniejszBieg();
        assertEquals(0, skrzynia.getAktBieg(), "Bieg nie może być mniejszy niż 0");

        // Próba wrzucenia biegu wyższego niż iloscBiegow (5)
        for (int i = 0; i < 10; i++) {
            skrzynia.zwiekszBieg();
        }
        assertEquals(5, skrzynia.getAktBieg(), "Bieg nie może przekroczyć maksymalnej liczby biegów");
    }

    @Test
    void testZerujBieg() {
        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        skrzynia.zwiekszBieg();
        sprzeglo.zwolnij();

        skrzynia.zerujBieg();
        assertEquals(0, skrzynia.getAktBieg());
        assertEquals(0.0, skrzynia.getAktPrzelozenie(), 0.001);
    }
}