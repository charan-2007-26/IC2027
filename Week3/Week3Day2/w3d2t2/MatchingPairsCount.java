package Week3Day2.w3d2t2;

public class MatchingPairsCount {
    public static void main(String[] args) {
        int []arr={1,2,3,4,5,6,7,8,9,0};
        int count=0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
               if (arr[i]==arr[j]) {
                count++;
               }
                 System.out.print(i+""+j+" ");
            }
            System.out.println();
           
        }System.out.println("Matching Pairs Count : "+count);
    }
    
}
