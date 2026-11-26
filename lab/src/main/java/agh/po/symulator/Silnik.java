package agh.po.symulator;

public class Silnik extends Komponent {
    private int maxObroty;
    private int obroty;

    public Silnik(String nazwa, double waga, double cena, String producent, String model, int maxObroty) {
        super(nazwa, waga, cena, producent, model);
        this.maxObroty = maxObroty;
        this.obroty = 0;
    }

    public void uruchom() {
        this.obroty = 800; // obroty biegu jałowego
        System.out.println("Silnik uruchomiony. Obroty: " + obroty);
    }

    public void zatrzymaj() {
        this.obroty = 0;
        System.out.println("Silnik zatrzymany. Obroty: 0");
    }

    public void zwiekszObroty() {
        if (obroty > 0) { // można zwiększać tylko przy włączonym silniku
            if (obroty + 500 <= maxObroty) {
                obroty += 500;
            } else {
                obroty = maxObroty;
            }
            System.out.println("Zwiększono obroty do: " + obroty);
        } else {
            System.out.println("Najpierw uruchom silnik!");
        }
    }

    public void zmniejszObroty() {
        if (obroty > 800) {
            obroty = Math.max(800, obroty - 500);
            System.out.println("Zmniejszono obroty do: " + obroty);
        }
    }

    public int getObroty() {
        return obroty;
    }

    public int getMaxObroty() {
        return maxObroty;
    }
}