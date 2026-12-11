import java.util.HashMap;
import java.util.Map;

public class Question_19 {
    public static int longestSubarrayWithSumK(int[] arr, int k) {
        Map<Integer, Integer> firstPrefixIndex = new HashMap<>();
        firstPrefixIndex.put(0, -1);

        int prefixSum = 0;
        int longest = 0;
        for (int i = 0; i < arr.length; i++) {
            prefixSum += arr[i];
            if (firstPrefixIndex.containsKey(prefixSum - k)) {
                longest = Math.max(longest, i - firstPrefixIndex.get(prefixSum - k));
            }
            firstPrefixIndex.putIfAbsent(prefixSum, i);
        }
        return longest;
    }

    public static void main(String[] args) {
        int[] arr = {10, 5, 2, 7, 1, 9};
        System.out.println(longestSubarrayWithSumK(arr, 15));
    }
}
