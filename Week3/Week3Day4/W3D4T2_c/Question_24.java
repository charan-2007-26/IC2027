import java.util.HashMap;
import java.util.Map;

public class Question_24 {
    public static int longestSubarrayWithEqualZerosAndOnes(int[] arr) {
        Map<Integer, Integer> firstIndex = new HashMap<>();
        firstIndex.put(0, -1);

        int balance = 0;
        int longest = 0;
        for (int i = 0; i < arr.length; i++) {
            balance += (arr[i] == 0) ? -1 : 1;
            if (firstIndex.containsKey(balance)) {
                longest = Math.max(longest, i - firstIndex.get(balance));
            } else {
                firstIndex.put(balance, i);
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        int[] arr = {1, 1, 0, 1, 0, 0, 1};
        System.out.println(longestSubarrayWithEqualZerosAndOnes(arr));
    }
}
