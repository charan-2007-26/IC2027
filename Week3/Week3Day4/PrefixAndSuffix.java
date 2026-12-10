public class PrefixAndSuffix {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        //prefix sum
        int [] prefix=new int[arr.length];
        prefix[0]=arr[0];
        for (int i = 1; i < prefix.length; i++) {
            prefix[i]=prefix[i-1]+arr[i];
        }
        System.out.println("prefix sum");
        for (int i = 0; i < prefix.length; i++) {
           System.out.print(prefix[i]+" ");
        }
          System.out.println();
        //suffix sum
        int [] suffix=new int[arr.length];
        suffix[arr.length-1]=arr[arr.length-1];

        for (int i =suffix.length-2; i >=0; i--) {
            suffix[i]=suffix[i+1]+arr[i];
        }
        System.out.println("Suffix sum");
         for (int i = 0; i < suffix.length; i++) {
           System.out.print(suffix[i]+" ");
        }
}
}