public class Utils {

    public static int[] getListIntFromArgs(String[] args) {

        if (args == null) return null;
            
        int[] arr =  new int[args.length];
        
        for (int i = 0; i < args.length; i++) {
            arr[i] = Integer.parseInt(args[i]);
        }
        
        return arr;
    }

}
