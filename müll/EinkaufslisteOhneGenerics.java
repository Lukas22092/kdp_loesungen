import java.util.ArrayList;
public class EinkaufslisteOhneGenerics {


    public static void main(String[] args) {

        ArrayList<ListenELement<?, ?>> einkaufsliste = new ArrayList<>();
        ListenELement<String,Integer> mehl = new ListenELement<>("Mehl", 1);
        ListenELement<String,Integer> ei = new ListenELement<>("Ei", 6);
        ListenELement<Integer,String> ei2 = new ListenELement<>(4, "Keine Ahnung"); //lustig lol
        ListenELement<String,Integer> butter = new ListenELement<>("Butter", 2);

        einkaufsliste.add(mehl);
        einkaufsliste.add(ei);
        einkaufsliste.add(ei2);
        einkaufsliste.add(butter);

        for (Object o : einkaufsliste) System.out.println(o);
    }


    }


class ListenELement <T, U>{
    public T Produktname;
    public U Produktmenge;
    ListenELement(T name, U menge){Produktmenge = menge; Produktname = name;};
    @Override public String toString(){return Produktname + ": " + Produktmenge;}
}