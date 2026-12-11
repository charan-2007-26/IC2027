import java.util.HashMap;
import java.util.Map;

public class Question_23 {
    public static int countSubarraysDivisibleByK(int[] arr, int k) {
        if (k == 0) {
            throw new IllegalArgumentException("K must not be zero");
        }

        Map<Integer, Integer> remainderCount = new HashMap<>();
        remainderCount.put(0, 1);

        int prefixSum = 0;
        int count = 0;
        for (int value : arr) {
            prefixSum += value;
            int remainder = prefixSum % k;
            if (remainder < 0) {
                remainder += k;
            }

            count += remainderCount.getOrDefault(remainder, 0);
            remainderCount.put(remainder, remainderCount.getOrDefault(remainder, 0) + 1);
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr = {4, 5, 0, -2, -3, 1};
        System.out.println(countSubarraysDivisibleByK(arr, 5));
    }
}
