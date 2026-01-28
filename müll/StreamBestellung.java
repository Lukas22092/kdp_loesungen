package müll;
import java.util.List;

public class StreamBestellung {
enum Status {
        BEZAHLT, OFFEN, STORNIERT
    }

static class Bestellung {
    private final int bestellnummer;
    private final double betrag;
    private final List<String> artikel;
    private final Status status;


    public Bestellung(int bestellnummer, double betrag, List<String> artikel, Status status) {
        this.bestellnummer = bestellnummer;
        this.betrag = betrag;
        this.artikel = artikel;
        this.status = status;
            }
        

    public int getBestellnummer() {return bestellnummer;}
    public double getBetrag() {return betrag;}
    public List<String> getArtikel() {return artikel;}
    public Status getStatus() {return status;}
        }


    public static void main(String[] args) {
        List<Bestellung> bestellungen = List.of(
            new Bestellung(1, 10, List.of("Auto", "Haus"), Status.OFFEN),
            new Bestellung(2, 20, List.of("keinAuto", "keinHaus"), Status.BEZAHLT),
            new Bestellung(2, 2222220, List.of("motorrad", "schokolade"), Status.STORNIERT)
        );
            boolean result = bestellungen.stream().allMatch(bestellunge -> bestellunge.getArtikel().size() > 0 && bestellunge.getBetrag() > 0);

            System.out.println(result);

            System.out.println(bestellungen.stream().anyMatch(b -> b.getStatus() == Status.STORNIERT && b.getBetrag() > 100000));

    //bestellungen.stream().filter(b -> b.getStatus() == Status.BEZAHLT).peek(b -> System.out.println("bezahlt").map(Bestellung::getBetrag).reduce(0.0, Double::SUM);)



        //aufgabe 2.2:

        boolean ergebnis = true;
        for(Bestellung b: bestellungen)
        {
            if(!(b.betrag > 0 && b.artikel.size() > 0)){}
            {
                ergebnis = false;
                break;
            }
        }
        System.out.println(ergebnis);


        
        }
    }
