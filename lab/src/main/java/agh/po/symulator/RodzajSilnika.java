package agh.po.symulator;

public enum RodzajSilnika {
    BENZYNOWY("Benzynowy 1.6", 120.0, 6000.0, "Ford", "1.6", 6500),
    DIESEL("Diesel 2.0 TDI", 165.0, 9500.0, "VW", "2.0 TDI", 4500),
    SPORTOWY("Benzynowy 3.0 V6", 190.0, 18000.0, "Audi", "V6 TFSI", 7500);

    private final String nazwa;
    private final double waga;
    private final double cena;
    private final String producent;
    private final String model;
    private final int maxObroty;

    RodzajSilnika(String nazwa, double waga, double cena, String producent, String model, int maxObroty) {
        this.nazwa = nazwa;
        this.waga = waga;
        this.cena = cena;
        this.producent = producent;
        this.model = model;
        this.maxObroty = maxObroty;
    }

    public Silnik utworz() {
        return new Silnik(nazwa, waga, cena, producent, model, maxObroty);
    }

    @Override
    public String toString() {
        return nazwa + " (max " + maxObroty + " obr/min)";
    }
}
