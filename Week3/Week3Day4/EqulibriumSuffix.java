public class EqulibriumSuffix {
    public static void main(String[] args) {
        int[] arr={1,1,1,5,2,1};
        for (int i = arr.length-2; i > 0; i--) {
            int rightsum=0;
            int leftsum=0;
            int pivot=i;
            for (int j = arr.length-1; j >= 0; j--) {
                if(j<pivot){
                  rightsum+=arr[j];
                }else if (j>pivot) {
                    leftsum+=arr[j];
                }
            }
             if (leftsum==rightsum) {
            System.out.println("Index : "+pivot);
            break;
           }
        }
        
    }
}
