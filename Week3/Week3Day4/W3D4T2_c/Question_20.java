import java.util.HashMap;
import java.util.Map;

public class Question_20 {
    public static int countZeroSumSubarrays(int[] arr) {
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1);

        int prefixSum = 0;
        int count = 0;
        for (int value : arr) {
            prefixSum += value;
            count += prefixCount.getOrDefault(prefixSum, 0);
            prefixCount.put(prefixSum, prefixCount.getOrDefault(prefixSum, 0) + 1);
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr = {6, 3, -1, -3, -2, 7};
        System.out.println(countZeroSumSubarrays(arr));
    }
}
