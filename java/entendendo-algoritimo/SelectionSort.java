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
        int[] newArr = new int[arr.length];
        
        for (int i = 0; i < newArr.length; i++) {
            int small = findSmallest(arr);
            newArr[i] = arr[small];
            arr = Utils.removeElement(arr, small);
        }
        return newArr;
    }

    public static void main(String[] args) {
        //System.out.println(java.util.Arrays.toString(selectionSort(Utils.getListIntFromArgs(args))));
        int[] arr = selectionSort(Utils.getListIntFromArgs(args));

        for (int item : arr) System.out.println(item);
    }

}
