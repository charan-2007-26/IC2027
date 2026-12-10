public class Qestion_9 {
    public static void main(String[] args) {
        int[] arr={1,1,1,5,2,1};
         
         for (int i = 1; i < arr.length-1; i++) {
           int leftsum=0;
          int rightsum=0;
           int pivot=i;
            for (int j = 0; j < arr.length; j++) {
                if(j<pivot){
                  leftsum+=arr[j];
                }else if (j>pivot) {
                    rightsum+=arr[j];
                }
            }
             if (leftsum==rightsum) {
            System.out.println("Equilibrium Index : "+pivot);
            break;
         }
         }
        
        
    }
}
