public class NoequlibriumIndex {
    public static void main(String[] args) {
        int[] arr={1,3,5,2,2,};
         
        int totalSum=0;
        for (int i : arr) {
            totalSum+=arr[i];
        }
        System.out.println("Total Sum : "+totalSum);
    }
}
