package Week3Day2.w3d2t1;

public class searchElement {
    public static void main(String[] args) {
        int []arr={12,32,24,54,23,56,76,89,90};
        int target=23;
        for (int  i = 0; i < arr.length; i++) {
            if(arr[i]==target){
                System.out.println("Found");
                break;
            }
        }
    }
}
