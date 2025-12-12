import java.util.*;

class Solution {
    // Function to find number of intervals to remove
    public int eraseOverlapIntervals(int[][] intervals) {
        // Sort based on end time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

        // Initialize end with first interval's end
        int end = intervals[0][1];

        // Counter for non-overlapping intervals
        int count = 1;

        // Traverse remaining intervals
        for (int i = 1; i < intervals.length; i++) {
            // If no overlap
            if (intervals[i][0] >= end) {
                // Include this interval
                count++;
                // Update end time
                end = intervals[i][1];
            }
        }

        // Total to remove = total - non-overlapping
        return intervals.length - count;
    }
}

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[][] intervals = {{1,2}, {2,3}, {3,4}, {1,3}};
        System.out.println(sol.eraseOverlapIntervals(intervals));
    }
}