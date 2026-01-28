package müll;
public class enumsundso {

    public enum Jahreszeiten{
        WINTER, SOMMER, FRUEHLING, HERBST;
    }

    public static String matcher(Jahreszeiten input){
        switch (input) {
            case WINTER:
            return "Es ist Winter";
            case SOMMER:
            return "Es ist Sommer";
            case HERBST:
            return "Bald ist Winter :)";
            case FRUEHLING:
            return "Bald ist Sommer :)";
            default:
            return "please enter a valid Jahreszeit";
        }

    }

    public static int rec_sum(int n){

        if(n == 0){return 0;}
        
        int remainder = n % 10;

        return remainder + rec_sum(n/10);
    }



    public static String rec_palindrime(String str, int length, int counter ){
        String str_new = str.toLowerCase();
        if(length == 0){return "";}
        return (str_new.charAt(length - 1 ) +  rec_palindrime(str_new, length - 1, counter  +1));
    }



    public static boolean it_palindrime(String str, int length){
        String str_new = str.toLowerCase();
        String str_rev = "";

        while(length > 0){
            length--;
            str_rev += str_new.charAt(length);
        }


        return str_rev.equals(str_new);


    }
    
    










    public static void main(String[] args) {
        System.out.println(matcher(Jahreszeiten.WINTER));
        System.out.println(matcher(Jahreszeiten.SOMMER));
        System.out.println(matcher(Jahreszeiten.FRUEHLING));
        System.out.println(matcher(Jahreszeiten.HERBST));
        System.out.println(rec_sum(1234));



        
        String str = "radar";
        int counter = 0;
        String res = rec_palindrime(str, str.length(), counter);

        System.out.println(res.equals(str));


        System.out.println(it_palindrime(str, str.length()));

        }
}


