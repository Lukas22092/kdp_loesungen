class Studierender{

    private static int zaehler = 1;
    private int matrikelNr;
    private String name;


    Studierender(String name){
        this.name = name;
        this.matrikelNr = zaehler;
        zaehler++;
    }
    
    public String getName()
    {
        return name;
    }
    public int getMatrikelNummer(){
        return matrikelNr;
    }
    public void setName(String new_name){
        if(new_name.length() >= 2){
        this.name = new_name;
        System.out.println("Sucessfully changed name");
        }
        else{System.out.println("please enter a valid name instead");};

    }

    public void printVorliebe()
    {
        System.out.println("Student mit id " + this.matrikelNr + " mag lernen");
    }

    public void printLieblingsgetraenk(){
        System.out.println("Student mit id " + this.matrikelNr + " mag Kaffee");
    }




    public static void main(String[] args) {
        Studierender student = new Studierender("Lukas");
        Studierender student2 = new Studierender("nicht Lukas");

        System.out.println("Matrikelnummer: Lukas " + student.getMatrikelNummer());
        System.out.println("Matrikelnummer: nicht lukas" + student2.getMatrikelNummer());

        student.printLieblingsgetraenk();
        student.printVorliebe();
        student.setName("d"); 
        student.setName("Lukkkaaaassssss"); 



    }
}