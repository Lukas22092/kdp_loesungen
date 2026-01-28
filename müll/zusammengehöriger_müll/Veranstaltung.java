public class Veranstaltung {

    private String name;
    private Studierender[] studierende;
    private int counter = 0;

    Veranstaltung(String name, int plaetze){
        this.name = name;
        this.studierende = new Studierender[plaetze];
    }
    public String getName(){
        return name;
    }

    public Studierender[] getStudierende(){
        return studierende;
    } 

    public boolean einschreiben(Studierender s)
    {   
        //range based for loop würde hier nicht gehen wegen call by value vs call by refernce.

        if(counter < studierende.length){
            this.studierende[counter] = s;
            counter++;
            return true;
        }
        else{return false;}
    }






    
}
