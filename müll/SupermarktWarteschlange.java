package müll;
import java.util.LinkedList;
import java.util.Queue;

public class SupermarktWarteschlange {

    public static void main(String[] args) {
        Queue<String> warteschlange = new LinkedList<>();
        warteschlange.add("Lukas");
        warteschlange.add("Luisa");
        warteschlange.add("Samuel");
    

    while(!warteschlange.isEmpty()){
        String temp = warteschlange.poll();
        System.out.print(temp +" wurde gerade bedient\n");
    }

}

}