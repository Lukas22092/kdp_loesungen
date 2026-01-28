package müll;

class BuchungsException extends Exception{
    
    public BuchungsException(String message){
        super(message);
    } 
}
class Flug{
    private int seats; 
    Flug(int avaiable_seats){this.seats = avaiable_seats;};

    public void bucheSitz(String kundenname, int kundenalter) throws BuchungsException
    {
        if(kundenalter < 18) 
        {
            throw new BuchungsException("kunde ist zu jung");
        }
        else if(kundenname.isEmpty()) //mit .trim() noch prüfen wär nich dumm..
        {
            throw new BuchungsException("invalid buchungsarguments. please enter a name");

        }
        if(seats>0)
        {
                --seats;
                System.out.println("successfully ordered seat for " +kundenname + " who is "+ kundenalter +" years old");
        }
        else{throw new BuchungsException("not enough space left in the flight, sorry");}
    }
    public int getVerfuegbareSitze(){ return this.seats;}


}

public class Buchungssystem{
    public static void main(String[] args) {

        Flug flight = new Flug(2);
        Flug flight2 = new Flug(1);
        Flug flight3 = new Flug(1);

        try{
            flight.bucheSitz("lukas",20);
            flight.bucheSitz("lukas",21);
            flight.bucheSitz("lukas",21);
            flight.getVerfuegbareSitze();
            flight.bucheSitz("", 20);
            }
        catch(BuchungsException e){System.out.println(e.getMessage());}

    try{
        flight2.bucheSitz("", 20);
    }
    catch(BuchungsException e){System.out.println(e.getMessage());}

    try{
        flight3.bucheSitz("lukas", 10);
    }
    catch(BuchungsException e){System.out.println(e.getMessage());}






}
}
