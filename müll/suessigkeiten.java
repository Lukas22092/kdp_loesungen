package müll;
import java.util.ArrayList;

import java.util.stream.Collectors;
import java.util.List;
import java.util.Scanner;

public class suessigkeiten {


    private static ArrayList<String> list = new ArrayList<String>();

    private static List<Integer> numbers = List.of(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15);
    private static List<String> staedte = List.of("Bayreuth", "Hof", "Nürnberg", "Köln", "München", "Dresden", "New York");

    private static List<String> texte = List.of("hallo, test, tschüss, TADA!");



    public static void main(String[] args) {
        //aufgabe1
        list.add("Kekse");
        list.add("Apfel");
        list.add("Kssss");
        list = list.stream().filter(n->(n.indexOf("K") == 0)).sorted(String::compareToIgnoreCase).collect(Collectors.toCollection(ArrayList::new));
        System.out.println(list);

        //aufgabe2
        int input = 40;
        numbers.stream().map(n->n*n).filter(n->((n < input) && n % 2 == 0 )).forEach(System.out::println);

        //aufgabe3
        System.out.println("vor filtern : " + staedte.size()); 
        int max_length = 6;
        staedte = staedte
            .stream()
            .filter(n -> (n.length() >= max_length))
            .map(String::toUpperCase)
            .sorted()
            .peek(System.out::println)
            .toList();

        System.out.println("amount of staedte : " + staedte.size()); 
                                                                                                        //"foo" -> size = 3, last index is 2
        //texte.stream().map(String::trim).filter(n -> (n.size() % 2 != 0)).map(n->n.toLowerCase()).map(n -> n[n.size() -1  == '!'].map(String::toUpperCase)).sorted(String::compareToIgnoreCase).forEach(System.out::println);



        }
}
