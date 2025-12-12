public class  {
    
}

import java.util.*;

class Pair {
    int value;   // the element value
    int arrIdx;  // from which array
    int eleIdx;  // at which index inside that array

    Pair(int value, int arrIdx, int eleIdx) {
        this.value = value;
        this.arrIdx = arrIdx;
        this.eleIdx = eleIdx;
    }
}

public class Solution {

    public static List<Integer> mergeKSortedArrays(int[][] arr) {

        int k = arr.length;  // number of arrays
        PriorityQueue<Pair> minHeap = new PriorityQueue<>(
                (a, b) -> a.value - b.value
        );

        // STEP 1: Push the first element of every array into the heap
        for (int i = 0; i < k; i++) {
            if (arr[i].length > 0) {  // avoid empty arrays
                minHeap.add(new Pair(arr[i][0], i, 0));
            }
        }

        List<Integer> result = new ArrayList<>();

        // STEP 2: Process the min-heap
        while (!minHeap.isEmpty()) {

            // Pop the smallest element
            Pair top = minHeap.poll();
            result.add(top.value);

            int arrayIndex = top.arrIdx;
            int elementIndex = top.eleIdx;

            // STEP 3: Insert the next element from the same array
            if (elementIndex + 1 < arr[arrayIndex].length) {
                int nextValue = arr[arrayIndex][elementIndex + 1];
                minHeap.add(new Pair(nextValue, arrayIndex, elementIndex + 1));
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[][] arr = {
            {1, 4, 7},
            {2, 5, 8},
            {3, 6, 9}
        };

        List<Integer> result = mergeKSortedArrays(arr);
        System.out.println(result);  // [1,2,3,4,5,6,7,8,9]
    }
}
