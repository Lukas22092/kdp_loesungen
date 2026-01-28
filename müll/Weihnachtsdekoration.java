package weihnachten;

public interface Weihnachtsdekoration{
    double berechneKosten();
    String beschreibeDekoration();
}

class Weihnachtsbaum implements Weihnachtsdekoration{
    public double height;


    @Override
    public double berechneKosten() {
        return height * 10;
    }

    @Override
    public String beschreibeDekoration() {
        return "Ein Weihnachtsbaum der höhe "+ height;
    }
}
class Lichterkette implements Weihnachtsdekoration{
    public double length;

    @Override
    public double berechneKosten() {
        return length * 5;
    }
    @Override
    public String beschreibeDekoration() {
        return "Eine Lichterkette der länge "+ length;
    }

}

