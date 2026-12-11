import java.util.HashMap;
import java.util.Map;

public class Question_25 {
    public static int countSubarraysWithGivenXor(int[] arr, int k) {
        Map<Integer, Integer> prefixXorCount = new HashMap<>();
        prefixXorCount.put(0, 1);

        int prefixXor = 0;
        int count = 0;
        for (int value : arr) {
            prefixXor ^= value;
            count += prefixXorCount.getOrDefault(prefixXor ^ k, 0);
            prefixXorCount.put(prefixXor, prefixXorCount.getOrDefault(prefixXor, 0) + 1);
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 2, 6, 4};
        System.out.println(countSubarraysWithGivenXor(arr, 6));
    }
}
