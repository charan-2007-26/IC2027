package part_4;

public class SumPossiblePair {
     public static void main(String[] args) {
        int []arr1={1,2,3,4,5,6,7,8,9};
        int []arr2={9,8,7,6,5,4,3,2,1};
        int target=10;
        int count=0;
       
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr2.length; j++) {
                int sum=arr1[i]+arr2[j];
                if (sum==target) {
                    count++;
                }else{
                    continue;
                }
                
               }
            }
            System.out.println(count);
        }
    }
    

