package Week3Day2.w3d2t1;

public class FML {
    public static void main(String[] args) {
        int [] numbers = {1, 2, 3, 4, 5};//inside the array we have 5 elements, so the first element is 1, the middle element is 3 and the last element is 5
        int firstElement=numbers[0];//accessing the first element of the array using index 0
        int middleElement=numbers[numbers.length/2]; //accessing the middle element of the array using the length of the array divided by 2
        int lastElement=numbers[numbers.length-1];//accessing the last element of the array using the length of the array minus 1
        System.out.println("First element: " + firstElement);   
        System.out.println("Middle element: " + middleElement);
        System.out.println("Last element: " + lastElement); 
    }
    
}
