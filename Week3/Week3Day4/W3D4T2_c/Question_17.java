import java.util.HashMap;
import java.util.Map;

public class Question_17 {
    public static int countSubarraysWithSumK(int[] arr, int k) {
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1);

        int prefixSum = 0;
        int count = 0;
        for (int value : arr) {
            prefixSum += value;
            count += prefixCount.getOrDefault(prefixSum - k, 0);
            prefixCount.put(prefixSum, prefixCount.getOrDefault(prefixSum, 0) + 1);
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 5, 1, 6, 8, 9};
        System.out.println(countSubarraysWithSumK(arr, 7));
    }
}
