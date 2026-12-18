package agh.po.symulator;

import java.util.ArrayList;
import java.util.List;

public class Samochod extends Thread {
    private boolean stanWlaczenia;
    private String nrRejest;
    private String model;
    private double predkoscMax;
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja aktualnaPozycja;
    private volatile Pozycja cel;

    private final List<SamochodListener> listeners = new ArrayList<>();

    public synchronized void addListener(SamochodListener l) {
        listeners.add(l);
    }

    public synchronized void removeListener(SamochodListener l) {
        listeners.remove(l);
    }

    private synchronized void notifyListeners() {
        for (SamochodListener l : listeners) {
            l.update();
        }
    }

    public Samochod(String nrRejest, String model, double predkoscMax, Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja aktualnaPozycja) {
        this.nrRejest = nrRejest;
        this.model = model;
        this.predkoscMax = predkoscMax;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.aktualnaPozycja = aktualnaPozycja;
        this.stanWlaczenia = false;
        setDaemon(true);
        start();
    }

    public void wlacz() {
        if (!stanWlaczenia) {
            stanWlaczenia = true;
            silnik.uruchom();
            notifyListeners();
        }
    }

    public void wylacz() {
        if (stanWlaczenia) {
            stanWlaczenia = false;
            silnik.zatrzymaj();
            skrzynia.zerujBieg();
            notifyListeners();
        }
    }

    // --- Metody opakowujące (powiadamiają obserwatorów) ---
    public void zwiekszBieg() throws SamochodException {
        skrzynia.zwiekszBieg();
        notifyListeners();
    }

    public void zmniejszBieg() throws SamochodException {
        skrzynia.zmniejszBieg();
        notifyListeners();
    }

    public void zwiekszObroty() {
        silnik.zwiekszObroty();
        notifyListeners();
    }

    public void zmniejszObroty() {
        silnik.zmniejszObroty();
        notifyListeners();
    }

    public void wcisnijSprzeglo() {
        skrzynia.getSprzeglo().wcisnij();
        notifyListeners();
    }

    public void zwolnijSprzeglo() {
        skrzynia.getSprzeglo().zwolnij();
        notifyListeners();
    }

    public void jedzDo(Pozycja nowyCel) {
        this.cel = nowyCel;
    }

    @Override
    public void run() {
        double dt = 0.1;
        while (!isInterrupted()) {
            Pozycja docelowa = cel;
            if (docelowa != null && !aktualnaPozycja.rowna(docelowa)) {
                double predkosc = getAktPredkosc();
                if (predkosc > 0) {
                    aktualnaPozycja.przemiesc(docelowa, predkosc, dt);
                    notifyListeners();
                }
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    public boolean isStanWlaczenia() {
        return stanWlaczenia;
    }

    public double getWaga() {
        // Sumuje wagę komponentów składowych (z uwzględnieniem sprzęgła wewnątrz skrzyni)
        return silnik.getWaga() + skrzynia.getWaga() + skrzynia.getSprzeglo().getWaga();
    }

    public double getAktPredkosc() {
        if (!stanWlaczenia || skrzynia.getAktBieg() == 0 || skrzynia.getSprzeglo().isStanSprzegla()) {
            return 0.0;
        }
        // Obliczenie prędkości na podstawie obrotów i przełożenia z ograniczeniem do predkoscMax
        double obliczonaPredkosc = (silnik.getObroty() / 100.0) * skrzynia.getAktBieg() * 2.5;
        return Math.min(obliczonaPredkosc, predkoscMax);
    }

    public Pozycja getAktPozycja() {
        return aktualnaPozycja;
    }

    public String getModel() {
        return model;
    }

    public String getNrRejest() {
        return nrRejest;
    }

    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return skrzynia;
    }

    @Override
    public String toString() {
        return model + " (" + nrRejest + ")";
    }
}