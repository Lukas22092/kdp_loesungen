import java.util.stream.IntStream;
public class Test {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4};

        IntStream.range(0, arr.length)
                .forEach(i -> {
                    int thing = arr[i];
                    System.out.println("index = " + i + ", value = " + thing);
                });
    }    
}
