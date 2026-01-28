package weihnachten;


import java.util.ArrayList;
import java.util.Arrays;
public class Weihnachtsmarkt {
    public static void main(String[] args) {

        Weihnachtsbaum tree = new Weihnachtsbaum();
        tree.height = 10;
        Weihnachtsbaum tree2 = new Weihnachtsbaum();
        tree2.height = 15;
        Lichterkette light = new Lichterkette();
        light.length = 10;
        Lichterkette light2 = new Lichterkette();
        light2.length = 5;
        
        ArrayList<Weihnachtsdekoration> dekorationen = new ArrayList<>(Arrays.asList(tree, tree2, light, light2 ));    
        double sum=0;
        for (Weihnachtsdekoration thing : dekorationen)
        {
            System.out.println(thing.beschreibeDekoration());
            sum+= thing.berechneKosten();
        }

        System.out.println("Kosten : "+ sum);


    }


}