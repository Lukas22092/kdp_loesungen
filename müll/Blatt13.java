package müll;
import java.util.function.Predicate;
import java.util.Scanner;
public class Blatt13{

    public static String validate(java.util.function.Predicate<String> function, Scanner scanner)
    {
        while(true)
        {
            System.out.println("please enter string");
            String input = scanner.nextLine();
            if(function.test(input)){
                return input;
            }
        }

    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        java.util.function.Predicate<String> lambda = str -> str.length() >= 5;
        java.util.function.Predicate<String> lambda2 = str -> (!str.isEmpty() && (str.equals(str.toUpperCase())));
        java.util.function.Predicate<String> lambda3 = str -> 
        {
            try
            {
                Integer.parseInt(str);
            }
            catch(NumberFormatException e)
            {
                return false;
            }
            return true;
        };

        validate(lambda3, scanner);
    }
}
