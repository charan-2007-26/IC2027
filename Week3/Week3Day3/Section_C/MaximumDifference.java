package Section_C;

import java.util.Scanner;

public class MaximumDifference {
    public static void main(String[] args) {
        int[] arr = {7, 1, 5, 3, 6, 4};

        int minSoFar = arr[0];
        int maxDiff = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] - minSoFar > maxDiff) {
                maxDiff = arr[i] - minSoFar;
            }
            if (arr[i] < minSoFar) {
                minSoFar = arr[i];
            }
        }

        System.out.println(maxDiff);
    }
}
