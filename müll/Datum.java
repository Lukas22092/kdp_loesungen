package müll;
public class Datum {
    private int tag, monat, jahr;


    public int getTag(){return tag;}
    public int getMonat(){return monat;}
    public int getJahr(){return jahr;}

    public boolean setTag(int tag){return (tag <= 31 && tag >= 1) ? (this.tag = tag)>=1 : false;}
    public boolean setMonat(int monat){return (monat <= 12 && monat >= 1) ? (this.monat = monat)>=1 : false;}
    public boolean setJahr(int jahr){return (jahr >= 0 ) ? (this.jahr = jahr)>=0 : false;}


    public static void main(String[] args) {
        Datum datum = new Datum();
        System.out.println(datum.setTag(12));
        System.out.println(datum.setMonat(12));
        System.out.println(datum.setJahr(2));
        }
}