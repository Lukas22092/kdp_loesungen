public class Test {
    public static void main(String[] args) {

        Veranstaltung veranstaltung = new Veranstaltung("KDP Übung", 3);

        Studierender st1 = new Studierender("Anna");
        Studierender st2 = new Studierender("Ben");
        Studierender st3 = new Studierender("CHarlotte");
        Studierender st4 = new Studierender("David");


        System.out.println(st1.getName() + " " + veranstaltung.einschreiben(st1));
        System.out.println(st2.getName() + " " +veranstaltung.einschreiben(st2));
        System.out.println(st3.getName() + " " + veranstaltung.einschreiben(st3));
        System.out.println(st4.getName() + " "  +veranstaltung.einschreiben(st4));

        
        
        Studierender[] students = veranstaltung.getStudierende();

        for(Studierender s : students)
        {
            System.out.println("Name: " + s.getName() + "Nummer: " + s.getMatrikelNummer());
        }

        Informatikstudent info_lukas = new Informatikstudent("lukas");
        info_lukas.printVorliebe();

        info_lukas.printLieblingsgetraenk();


        Veranstaltung OOP_demo = new Veranstaltung("OOP Demo", 2);
        
        OOP_demo.einschreiben(st1);
        OOP_demo.einschreiben(info_lukas);


        System.out.println("NOW PRINTING THE LAST TASK");
        Studierender[] stundents = OOP_demo.getStudierende();
        for(Studierender st : stundents){

            System.out.print("Name : " + st.getName() + " ");
            st.printVorliebe();

        }


    }




    
}
