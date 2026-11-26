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

    public void zwiekszBieg() {
        if (sprzeglo.isStanSprzegla()) {
            if (aktualnyBieg < iloscBiegow) {
                aktualnyBieg++;
                aktualizujPrzelozenie();
                System.out.println("Wrzucono bieg: " + aktualnyBieg);
            } else {
                System.out.println("Osiągnięto maksymalny bieg!");
            }
        } else {
            System.out.println("Błąd: Wciśnij sprzęgło przed zmianą biegu!");
        }
    }

    public void zmniejszBieg() {
        if (sprzeglo.isStanSprzegla()) {
            if (aktualnyBieg > 0) {
                aktualnyBieg--;
                aktualizujPrzelozenie();
                System.out.println("Zredukowano bieg do: " + aktualnyBieg);
            } else {
                System.out.println("Skrzynia jest już na luzie (0).");
            }
        } else {
            System.out.println("Błąd: Wciśnij sprzęgło przed zmianą biegu!");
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