package part_3;

public class SmallestElement {
    public static void main(String[] args) {
        int[] arr={12,322,43,534,546,46,566758,987,89079,63,642221,423,6,54765};
        int Smallest=arr[0];
        for (int i =0; i <arr.length; i++) {
            if (arr[i]<Smallest) {
                Smallest=arr[i];
            }else{
                continue;
            }
        }
        System.out.println("Smallest Element : "+Smallest);
    }
}
