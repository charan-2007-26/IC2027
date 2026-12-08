package part_3;

public class GreaterdigitsOfNumber {
   public static void main(String[] args) {
        int[] arr={12,322,43,534,546,46,566758,987,89079,63,642221,423,6,54765};
        int target=423;
        int count=0;
        for (int i =0; i <arr.length; i++) {
            if (arr[i]>target) {
                count++;
            }
        }
        System.out.println("greatest element count : "+count);
    }
    
}
