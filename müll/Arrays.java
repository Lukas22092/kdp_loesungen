package müll;
import java.util.Scanner;


class Arrays {
    public static void main(String[] args) {

        int[][] arr = new int[4][4];

        int counter = 1;
        for(int i = 0; i < arr.length; i++){
            for(int j=0; j < arr[i].length; j++){
                arr[i][j] = counter;
                counter++;
            }
        }
        
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[i].length; j++){
                System.out.print(arr[i][j] + "\t");

            }
            System.out.println();
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter a number :)");
        int n_ = scanner.nextInt();

        System.err.println(Aufgabe2.Aufgabe_(n_));


        scanner.close();

    }
}

class Aufgabe2{

    public static int Aufgabe_(int n){
        int res = 1;

        while(n >= 1){
            res = res * n;
            n--;
        }

        return res;


    }


}