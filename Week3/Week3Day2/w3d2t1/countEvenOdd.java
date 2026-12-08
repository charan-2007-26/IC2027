package Week3Day2.w3d2t1;

public class countEvenOdd {
    public static void main(String[] args) {
      int []arr={1,2,3,4,5,6,7,8,9,10};
      int evenCount=0;
      int OddCount=0;
      for (int i = 0; i < arr.length; i++) {
         if (arr[i]%2==0) {
            evenCount++;
         }else{
            OddCount++;
         }

      }
      System.out.println("Even Count : "+evenCount);
      System.out.println("Odd Count : "+OddCount);
    }
}
