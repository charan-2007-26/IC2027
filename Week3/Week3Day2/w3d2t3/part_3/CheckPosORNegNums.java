package part_3;

public class CheckPosORNegNums {
     public static void main(String[] args) {
        int[] arr={12,322,43,534,546,46,566758,987,-79,63,642221,423,6,54765};
        for (int i =0; i <arr.length; i++) {
            if (arr[i]>0) {
                 continue;
            }else{
               System.out.println("Negative Number "+arr[i]);
            }
        }
        
    }
}
