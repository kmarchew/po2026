package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent {
    private int aktualnyBieg;
    private int iloscBiegow;
    private double aktualnePrzelozenie;
    private Sprzeglo sprzeglo;

    public SkrzyniaBiegow(String nazwa, double waga, double cena, String producent, String model, int iloscBiegow, Sprzeglo sprzeglo) {
        super(nazwa, waga, cena, producent, model);
        this.iloscBiegow = iloscBiegow;
        this.sprzeglo = sprzeglo;
        this.aktualnyBieg = 0; // 0 oznacza bieg jałowy (luz)
        this.aktualnePrzelozenie = 0.0;
    }

    public void zwiekszBieg() throws SamochodException {
        if (!sprzeglo.isStanSprzegla()) {
            throw new SamochodException("Nie można zwiększyć biegu – wciśnij najpierw sprzęgło!");
        }
        if (aktualnyBieg < iloscBiegow) {
            aktualnyBieg++;
            aktualizujPrzelozenie();
        } else {
            throw new SamochodException("Osiągnięto już maksymalny bieg (" + iloscBiegow + ")!");
        }

    }

    public void zmniejszBieg() throws SamochodException {
        if (!sprzeglo.isStanSprzegla()) {
            throw new SamochodException("Nie można zmniejszyć biegu – wciśnij najpierw sprzęgło!");
        }
        if (aktualnyBieg > 0) {
            aktualnyBieg--;
            aktualizujPrzelozenie();
        } else {
            throw new SamochodException("Skrzynia jest już na biegu jałowym (0)!");
        }
    }

    public void zerujBieg() {
        this.aktualnyBieg = 0;
        this.aktualnePrzelozenie = 0.0;
    }

    private void aktualizujPrzelozenie() {
        // Przykładowe przełożenie zależne od biegu
        if (aktualnyBieg == 0) {
            aktualnePrzelozenie = 0.0;
        } else {
            aktualnePrzelozenie = 3.5 - (aktualnyBieg * 0.4);
        }
    }

    public int getAktBieg() {
        return aktualnyBieg;
    }

    public double getAktPrzelozenie() {
        return aktualnePrzelozenie;
    }

    public Sprzeglo getSprzeglo() {
        return sprzeglo;
    }
}