import java.util.HashSet;
import java.util.Set;

public class Question_18 {
    public static boolean hasZeroSumSubarray(int[] arr) {
        Set<Integer> prefixSums = new HashSet<>();
        int prefixSum = 0;

        for (int value : arr) {
            prefixSum += value;
            if (prefixSum == 0 || !prefixSums.add(prefixSum)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, -3, 1, 6};
        System.out.println(hasZeroSumSubarray(arr));
    }
}
