public class Question_13 {
    public static void main(String[] args) {
        int[] arr={10,12,34,23,56};
        //prefix sum
        int prefix=0;
        for (int i = 0; i < arr.length; i++) {
            prefix+=arr[i];
            arr[i]=prefix;
        }
        //max prefix sum
        int maxprefix=0;
        for (int i = 0; i < arr.length; i++) {
            if (maxprefix<arr[i]) {
                maxprefix=arr[i];
            }
            
        }
        System.out.println("maximum prefix sum of an array : "+maxprefix);
    }
}
