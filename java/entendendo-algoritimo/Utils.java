public class Utils {

    public static int[] getListIntFromArgs(String[] args) {

        if (args == null) return null;
            
        int[] arr =  new int[args.length];
        
        for (int i = 0; i < args.length; i++) {
            arr[i] = Integer.parseInt(args[i]);
        }
        
        return arr;
    }

    public static int[] removeElement(int[] arr, int index) {
        int[] newArr = new int[arr.length -1];
        int j = 0;

        for (int i = 0; i < arr.length; i++) {
            if (i != index) {
                newArr[j] = arr[i];
                j++;
            }
        }
        return newArr;
    }

}
