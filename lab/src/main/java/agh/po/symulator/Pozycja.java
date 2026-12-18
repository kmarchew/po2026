package agh.po.symulator;

public class Pozycja {
    private double x;
    private double y;

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public synchronized void aktualizujPozycje(double deltaX, double deltaY) {
        this.x += deltaX;
        this.y += deltaY;
    }

    public synchronized void przemiesc(Pozycja cel, double v, double dt) {
        if (v <= 0 || dt <= 0) {
            return; // Brak ruchu przy zerowej prędkości lub zerowym czasie
        }

        double dx = cel.getX() - this.x;
        double dy = cel.getY() - this.y;
        double odleglosc = Math.sqrt(dx * dx + dy * dy);

        // Dystans możliwy do pokonania w czasie dt
        double dystansKroku = v * dt;

        if (dystansKroku >= odleglosc) {
            // Dotarliśmy do celu (nie przekraczamy go)
            this.x = cel.getX();
            this.y = cel.getY();
        } else {
            // Przesunięcie proporcjonalne w kierunku celu (cosinus i sinus kąta)
            double deltaX = dystansKroku * (dx / odleglosc);
            double deltaY = dystansKroku * (dy / odleglosc);
            aktualizujPozycje(deltaX, deltaY);
        }
    }

    public synchronized boolean rowna(Pozycja inna) {
        if (inna == null) {
            return false;
        }
        double tolerancja = 0.001;
        return Math.abs(this.x - inna.getX()) < tolerancja
                && Math.abs(this.y - inna.getY()) < tolerancja;
    }

    public synchronized String getPozycja() {
        return String.format("(%.2f, %.2f)", x, y);
    }

    public synchronized double getX() {
        return x;
    }

    public synchronized double getY() {
        return y;
    }
}