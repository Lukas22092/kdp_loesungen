package müll;
import java.util.ArrayList;
import java.util.Collections;

public class Einkaufsliste {

    private static ArrayList<String> list = new ArrayList<String>();


    
    public static boolean fuegeEintragHinzu(String einkauf){
        list.add(einkauf);
        return true;
    }

    public static boolean entferneEintrag(String el){
        if(list.contains(el))
            {
            list.remove(el);
            return true;
        }
        return false;
    }

    public static boolean sortiereListe()
    {   Collections.sort(list);
        return true;
    }

    public static void main(String[] args) {
        fuegeEintragHinzu("wasser");
        fuegeEintragHinzu("brot");
        fuegeEintragHinzu("spaghetti");
        fuegeEintragHinzu("reis");
        entferneEintrag("wasser");

        sortiereListe();


        System.out.println(list);

    }
    
}
