/**
 * Ordenação por seleção
 * Notação Big O: O(n2)
 */

public class SelectionSort {

    // public static int findSmallest(int[] arr){
    //     int small = arr[0];
    //     int smallIndex = 0;

    //     for (int i = 0; i < arr.length; i++) {
    //         if (arr[i] < small) {
    //             small = arr[i];
    //             smallIndex = i;
    //         }
    //     } 

    //     return smallIndex;
    // }

    // public static int[] selectionSort(int[] arr) {
    //     int[] newArr = new int[arr.length];
        
    //     for (int i = 0; i < newArr.length; i++) {
    //         int small = findSmallest(arr);
    //         newArr[i] = arr[small];
    //         arr = Utils.removeElement(arr, small);
    //     }
    //     return newArr;
    // }

    public static int findSmallest(int[] arr, int start) {
        int smallIndex = start;

        for (int i = start + 1; i < arr.length; i++) {
            if (arr[i] < arr[smallIndex]) {
                smallIndex = i;
            }
        }

        return smallIndex;
    }

    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];

        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static int[] selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int smallIndex = findSmallest(arr, i);

            if (i != smallIndex) {
                swap(arr, i, smallIndex);
            }
        }

        return arr;
    }

    public static void main(String[] args) {
        //System.out.println(java.util.Arrays.toString(selectionSort(Utils.getListIntFromArgs(args))));
        int[] arr = Utils.getListIntFromArgs(args);

        selectionSort(arr);

        for (int item : arr) {
            System.out.println(item);
        }
            
    }

}
