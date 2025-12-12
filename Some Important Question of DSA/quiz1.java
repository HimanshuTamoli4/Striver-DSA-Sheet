// 🧩 Problem Statement

// You are given an array of integers.
// You must combine all elements into a single number by repeatedly merging two numbers at a time.

// Rules:

// In one operation, you must select any two numbers, merge them (replace them with their sum), and pay a cost equal to that sum.

// Continue merging until only one number remains in the array.

// Your goal is to minimize the total cost of all merge operations.

import java.util.*;

public class Solution {
    public static long getMinimumCost(List<Integer> arr) {
        // Edge case: empty or single element array
        if (arr == null || arr.size() <= 1) return 0;

        // Create a min-heap
        PriorityQueue<Long> pq = new PriorityQueue<>();
        for (int num : arr) {
            pq.add((long) num);
        }

        long totalCost = 0;

        // Keep merging until one number remains
        while (pq.size() > 1) {
            long first = pq.poll();   // smallest
            long second = pq.poll();  // second smallest
            long mergeCost = first + second;
            totalCost += mergeCost;
            pq.add(mergeCost);  // add the merged value back
        }

        return totalCost;
    }

    // Example usage
    public static void main(String[] args) {
        List<Integer> arr1 = Arrays.asList(9, 8, 2);
        List<Integer> arr2 = Arrays.asList(5, 3, 5, 2);
        System.out.println(getMinimumCost(arr1)); // 29
        System.out.println(getMinimumCost(arr2)); // 30
    }
}
    