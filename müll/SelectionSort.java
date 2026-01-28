package müll;
class SelectionSort {

    public static void swap(int[] arr, int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

    public static int[] selectionsort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int current_min = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[current_min]) {
                    current_min = j;
                }
            }
            swap(arr, i, current_min);
            
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 433, 2};
        arr = selectionsort(arr);

        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
