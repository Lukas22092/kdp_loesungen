package müll;
import java.util.ArrayList;

class Exceptionsundso{

    public static ArrayList<String> names = new ArrayList<>();

    public static void add_name(String name) 
    {
        //checke auch name.trim().is_Empty() -> trim removed whitespaces 
        if (name.equals("")) {throw new IllegalArgumentException("invalid name to add to array");}
        names.add(name);

    }
    public static void remove_name(String name) 
    {
        if(!names.remove(name)){throw new IllegalArgumentException("didnt find element to remove :" +name);};
    }
    public static void show_names(){
        //noch checken ob die Liste leer ist..
        for(String thing : names){
            System.out.println(thing);
        }
    }
    public static void main(String[] args) 
    {
        try
        {
        add_name("Lukas");
        add_name("Lukas2");
        add_name("Luisa");
        //add_name("");
        remove_name("dsadas");
        System.out.println("People in the array ");
        } 
        catch(IllegalArgumentException e) { System.out.println(e.getMessage());}
        show_names();

    }
}