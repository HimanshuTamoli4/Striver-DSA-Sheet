public class 04_Maximum_k_Sum_Combinations {
    
}
import java.util.*;

public class Solution {

    // Helper class to store sum and indices
    static class Pair {
        int sum;
        int i;
        int j;

        Pair(int sum, int i, int j) {
            this.sum = sum;
            this.i = i;
            this.j = j;
        }
    }

    public static List<Integer> maxKSumCombinations(int[] A, int[] B, int K) {
        int n = A.length;
        List<Integer> result = new ArrayList<>();

        if (n == 0 || K <= 0) return result;

        // 1. Sort both arrays in descending order
        Arrays.sort(A);
        Arrays.sort(B);
        reverse(A);
        reverse(B);

        // 2. Max-heap (PriorityQueue with custom comparator on sum)
        PriorityQueue<Pair> maxHeap = new PriorityQueue<>(
            (p1, p2) -> Integer.compare(p2.sum, p1.sum)
        );

        // 3. Set to keep track of used index pairs (i, j)
        Set<String> used = new HashSet<>();

        // 4. Push initial (0, 0)
        int initialSum = A[0] + B[0];
        maxHeap.add(new Pair(initialSum, 0, 0));
        used.add("0#0");

        // 5. Extract max K times
        while (K-- > 0 && !maxHeap.isEmpty()) {
            Pair current = maxHeap.poll();
            result.add(current.sum);

            int i = current.i;
            int j = current.j;

            // Neighbor (i + 1, j)
            if (i + 1 < n) {
                String key1 = (i + 1) + "#" + j;
                if (!used.contains(key1)) {
                    int sum1 = A[i + 1] + B[j];
                    maxHeap.add(new Pair(sum1, i + 1, j));
                    used.add(key1);
                }
            }

            // Neighbor (i, j + 1)
            if (j + 1 < n) {
                String key2 = i + "#" + (j + 1);
                if (!used.contains(key2)) {
                    int sum2 = A[i] + B[j + 1];
                    maxHeap.add(new Pair(sum2, i, j + 1));
                    used.add(key2);
                }
            }
        }

        return result;
    }

    // Utility to reverse array (since Arrays.sort gives ascending)
    private static void reverse(int[] arr) {
        int i = 0, j = arr.length - 1;
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    // For quick testing
    public static void main(String[] args) {
        int[] A = {1, 4, 2, 3};
        int[] B = {2, 5, 1, 6};
        int K = 4;

        List<Integer> ans = maxKSumCombinations(A, B, K);
        System.out.println(ans); // e.g. [10, 9, 9, 8]
    }
}
