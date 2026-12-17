package agh.po.symulator;

import java.util.ArrayList;
import java.util.List;

public class Samochod {
    private boolean stanWlaczenia;
    private String nrRejest;
    private String model;
    private double predkoscMax;
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja aktualnaPozycja;

    private final List<SamochodListener> listeners = new ArrayList<>();

    public void addListener(SamochodListener l) {
        listeners.add(l);
    }

    public void removeListener(SamochodListener l) {
        listeners.remove(l);
    }

    private void notifyListeners() {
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

    public void jedzDo(Pozycja cel) {
        if (!stanWlaczenia || skrzynia.getAktBieg() == 0) {
            System.out.println("Samochód nie może ruszyć (silnik wyłączony lub skrzynia na luzie).");
            return;
        }
        double deltaX = cel.getX() - aktualnaPozycja.getX();
        double deltaY = cel.getY() - aktualnaPozycja.getY();
        aktualnaPozycja.aktualizujPozycje(deltaX, deltaY);
        System.out.println("Samochód " + model + " dojechał do pozycji: " + aktualnaPozycja.getPozycja());
        notifyListeners();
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