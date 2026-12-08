package Week3Day2.w3d2t1;

public class sumofElements {
    public static void main(String[] args) {
        int [] numbers = {1, 2, 3, 4, 5};//inside the array we have 5 elements, so the first element is 1, the middle element is 3 and the last element is 5
        int sum=0;
        for(int i=0;i<numbers.length;i++){
            sum+=numbers[i];//adding each element of the array to the sum variable
        }
        System.out.println("Sum of all elements: " + sum);   
    }
    
}
