package gr.aueb.cf.ch6;

/**
 * Demonstrates Bubble Sort
 */
public class BubbleSort {

    public static void main(String[] args) {
        int[] arr = new int [] {8, 9, 6, 10, 3};;

    }


    public static int[] bubbleSort(int[] arr) {

        for (int i = arr.length; i > 0; i--) {
            for(int j = 0; j < i; j++) {
                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j+1);
                }
            }
        }

        return arr;
    }



    public static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
}
}
