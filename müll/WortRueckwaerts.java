package müll;
import java.util.Stack;
import java.util.Scanner;


public class WortRueckwaerts {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Stack<Character> stack = new Stack<>();

        System.out.println("Please enter a wort");
        String input = scanner.nextLine();

        for(char ch : input.toCharArray()){
            stack.push(ch);
        }

        int size = stack.size();
        while(size >0){
            char temp = stack.pop();
            System.out.print(temp);
            size--;
        }
        //auch smart : while (!stack.isEmpty()) ...benutzen



        scanner.close();
    }
    
}
