import java.util.HashMap;
import java.util.Map;

public class Question_22 {
    public static int countSubarraysWithEqualSum(int[] arr, int target) {
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1);

        int prefixSum = 0;
        int count = 0;
        for (int value : arr) {
            prefixSum += value;
            count += prefixCount.getOrDefault(prefixSum - target, 0);
            prefixCount.put(prefixSum, prefixCount.getOrDefault(prefixSum, 0) + 1);
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1, 2, 5};
        System.out.println(countSubarraysWithEqualSum(arr, 5));
    }
}
