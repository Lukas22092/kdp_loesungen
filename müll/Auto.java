public class Auto{

    static int anzahlAutos;
    String marke;
    float geschwindigkeit;

    public Auto(String marke){
        this.marke = marke;
        anzahlAutos++;
    }

    public static void zeigeAnzahlAutos(){
        System.out.println("Anzahl der Autos : " + anzahlAutos);
    }

    public void add_speed(float input){
        this.geschwindigkeit+= input;
    }

    public void remove_speed(float input){
        this.geschwindigkeit-= input;
    }

    public void show_info(){
        System.out.println("speed: " + geschwindigkeit);
        System.out.println("marke: " + marke);
    }

    




    public static void main(String[] args) {

        Auto car1 = new Auto("porsche");
        Auto car2 = new Auto("audi");

        Auto.zeigeAnzahlAutos();


        car1.add_speed(20.4f);
        car1.remove_speed(2.4f);

        car2.add_speed(30.8f);
        car2.show_info();

        Auto.zeigeAnzahlAutos();

    }
}