package Week3Day2.w3d2t1;

public class largestElement {
    public static void main(String[] args) {
        int[] arr={32,43,1,212,344,565,231,12,4324,36457,7};
        int largest=arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>largest){
                largest=arr[i];
                
            }
            
        }
        System.out.println("largest element : "+largest);
    }
    
}
