public class Question_12 {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};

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
            System.out.println("leftsum of "+i+" is "+leftsum);
            System.out.println("RightSum of "+i+" is "+rightsum);
        }
    }
}
