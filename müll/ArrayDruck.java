package müll;
class ArrayDruck{

    public static <T> void druckeArray(T[] arr ){
        for (T thing : arr){
            System.out.print(thing);
            System.out.print("\t");

        }
        System.out.println();
    }
    





    public static void main(String[] args) {
        Integer[] arr = {40, 55, 63, 17, 22};
        Double[] arr_fl = {40.3, 55.2, 6.3, 17.1, 22.4};
        String[] arr_str = {"hello", "world"};

        druckeArray(arr);
        druckeArray(arr_fl);
        druckeArray(arr_str);


    }


}