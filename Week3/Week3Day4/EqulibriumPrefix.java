public class EqulibriumPrefix {
    public static void main(String[] args) {
        int[] arr={1,1,1,2,5,1,1,3};
        
        for (int i = 1; i < arr.length-1; i++) {
            int leftsum=0;
            int rightsum=0;
            int pivot=i;
            for (int j = 0; j < arr.length; j++) {
                if (j<pivot) {
                    leftsum+=arr[j];
                }else if (j>pivot) {
                    rightsum+=arr[j];
                }
            }
             
           if (leftsum==rightsum) {
            System.out.println("Index : "+pivot);
            break;
           }
        
        }
        
    }
}
