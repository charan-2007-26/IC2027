package Section_D;

public class MatrixAddition {
    public static void main(String[] args) {
        int []arr={1,2,3,4,5};
        int []arr2={1,2,3,4,5};
        
        //Addition of two matrics
        System.out.println("Addition of two matrics values:");
        int []arr3=new int[arr.length];//stores the sum values
        for (int i = 0; i < arr3.length; i++) {
            arr3[i]=arr[i]+arr2[i];
            System.out.print(arr3[i]+" ");
        }

    }
}
