public class Question_14 {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};
        //Suffix sum of array
        int Suffix=arr.length-1;
        for (int i = arr.length-1; i >=0; i--) {
            Suffix+=arr[i];
            arr[i]=Suffix;
            
        }
        
        //max suffix
      int maxsuffix=0;
        for (int i = 0; i < arr.length; i++) {
            if (maxsuffix<arr[i]) {
                maxsuffix=arr[i];

            }
           
        }
        System.out.println("Max Suffix sum: "+maxsuffix);
    }
}
