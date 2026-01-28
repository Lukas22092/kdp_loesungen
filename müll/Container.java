class Container<T>{
    T value;
    Container(T input_value){value = input_value;}
    public void setValue(T value) { this.value = value;}
    public T getValue(){ return value;}

    public static void test() {
        Container<Integer> arr = new Container<>(42);

        arr.setValue(12);
        System.out.println(arr.getValue());
        arr.setValue(4322);
        System.out.println(arr.getValue());
        arr.setValue(2);
        System.out.println(arr.getValue());

    }


    public static <T> void vertausche(T[] arr, int i, int j)
    {
        if(arr == null || i > arr.length || j > arr.length || i < 0 || j < 0) throw new IllegalArgumentException("please enter valid indices");
        else
        {
        T temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        }
    }
    public static void main(String[] args){

        Integer[] arr1 = {1,2,3};

        vertausche(arr1, 0, 1);
        for (Integer el : arr1)
        {
            System.out.print(el);


        }

    
}
}

