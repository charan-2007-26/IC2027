public class prifix {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        //prefix sum
        int[] prefix=new int[arr.length];
        prefix[0]=arr[0];
        for (int i = 1; i < prefix.length; i++) {
            prefix[i]=prefix[i-1]+arr[i];
        }
         System.out.println("prefix sum");
        for (int i = 0; i < prefix.length; i++) {
           System.out.print(prefix[i]+" ");
        }
        System.out.println();
        System.out.println("range sum");
         int l=1;
         int r=3;
         int sum=0;
         /*for (int i = l; i <= r; i++) {//O(n)
            sum=sum+arr[i];
         }
         System.out.println(sum); */

         if (l==0) {//optimized
            System.out.println(prefix[r]);
         }else{
            sum=prefix[r]-(prefix[l-1]);
            System.out.println(sum);

         }

    }
}
