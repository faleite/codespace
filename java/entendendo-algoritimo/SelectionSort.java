/**
 * Ordenação por seleção
 * Notação Big O: O(n2)
 */

public class SelectionSort {

    public static int findSmallest(int[] arr){
        int small = arr[0];
        int smallIndex = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < small) {
                small = arr[i];
                smallIndex = i;
            }
        } 

        return smallIndex;
    }

    public static int[] selectionSort(int[] arr) {
       // int[] newArr = ;
        
        for (int i = 0; i < arr.length; i++) {
            int small = findSmallest(arr[i]);
            
        }
        return null;
    }

    public static void main(String[] args) {
        System.out.println(findSmallest(Utils.getListIntFromArgs(args)));
    }

}
