public class Question_11 {
    public static void main(String[] args) {
        int[] arr={1,2,3,4};
        int[] prefix=new int[arr.length];

        for (int i = 0; i < prefix.length; i++) {
            int product=1;
            for (int j = 0; j < prefix.length; j++) {
                if (i!=j) {
                    product*=arr[j];
                   
                }
            }
            prefix[i]=product;
        }


        for (int i = 0; i < prefix.length; i++) {
            System.out.print(prefix[i]+" ");
        }
    }
}
