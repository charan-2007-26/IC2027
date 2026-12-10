package Day_3_Tasks.Task_1;

public class BruteForce {
    public static void main(String[] args) {
        int[] IDs={101, 205, 301, 205, 405, 101, 501};
        System.out.println("Duplicate Elements :");
       
        for (int i = 0; i < IDs.length; i++) {
            int dup=IDs[i];
            for (int j = i+1; j < IDs.length; j++) {
                if (dup==IDs[j]) {
                    System.out.println(dup);
                    break;
                }
            }
        }
       
    }
}
