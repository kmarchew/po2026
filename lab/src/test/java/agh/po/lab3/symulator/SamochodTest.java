package agh.po.lab3.symulator;

import agh.po.symulator.Pozycja;
import agh.po.symulator.RodzajSilnika;
import agh.po.symulator.Samochod;
import agh.po.symulator.SamochodException;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

class SamochodTest {

    @Test
    void testRuchWatkuSamochoduIPowiadomienia() throws SamochodException, InterruptedException {
        Sprzeglo sprzeglo = new Sprzeglo("Sprzęgło", 10.0, 500.0, "LuK", "Std");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Manual 5", 50.0, 2000.0, "Getrag", "5MT", 5, sprzeglo);
        Samochod samochod = new Samochod(
                "KR 11111", "TestCar", 150.0,
                RodzajSilnika.BENZYNOWY.utworz(), skrzynia, new Pozycja(0.0, 0.0)
        );

        AtomicInteger powiadomienia = new AtomicInteger(0);
        samochod.addListener(powiadomienia::incrementAndGet);

        samochod.wlacz();
        samochod.wcisnijSprzeglo();
        samochod.zwiekszBieg();
        samochod.zwolnijSprzeglo();
        samochod.zwiekszObroty();

        samochod.jedzDo(new Pozycja(20.0, 0.0));
        Thread.sleep(600);

        assertTrue(samochod.getAktPozycja().getX() > 0.0, "Samochód powinien ruszyć w stronę celu");
        assertTrue(powiadomienia.get() > 0, "Obserwator powinien otrzymać powiadomienia");

        samochod.wylacz();
        samochod.interrupt();
    }
}
