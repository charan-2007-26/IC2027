package Day_3_Tasks.Task_1;
import java.util.*;

public class DuplicateTransactions {
    public static void main(String[] args) {
        int[] transactions = {101, 205, 301, 205, 405, 101, 501};
        
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new TreeSet<>();
        
        for (int id : transactions) {
            if (!seen.add(id)) {
                duplicates.add(id);
            }
        }
        
        System.out.print("Duplicate IDs: ");
        int count = 0;
        for (int dup : duplicates) {
            System.out.print(dup + (++count < duplicates.size() ? ", " : ""));
        }
    }
}