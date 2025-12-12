public class 08Coinchange {
    
}

// 1. Memoization Approach

import java.util.*;

class Solution {
    // Recursive function with memoization
    private long countWaysToMakeChangeUtil(int[] arr, int ind, int T, long[][] dp) {
        if (ind == 0) {
            return (T % arr[0] == 0) ? 1 : 0;
        }
        if (dp[ind][T] != -1) return dp[ind][T];

        long notTaken = countWaysToMakeChangeUtil(arr, ind - 1, T, dp);
        long taken = 0;
        if (arr[ind] <= T) {
            taken = countWaysToMakeChangeUtil(arr, ind, T - arr[ind], dp);
        }
        return dp[ind][T] = notTaken + taken;
    }

    public long countWaysToMakeChange(int[] arr, int n, int T) {
        long[][] dp = new long[n][T + 1];
        for (long[] row : dp) Arrays.fill(row, -1);
        return countWaysToMakeChangeUtil(arr, n - 1, T, dp);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        int target = 4;
        int n = arr.length;

        Solution sol = new Solution();
        System.out.println("The total number of ways is " + sol.countWaysToMakeChange(arr, n, target));
    }
}

// 2. Tabulation Approach
class TUF {
    // Function to count the ways to make change
    static long countWaysToMakeChange(int[] arr, int n, int T) {
        // Create a 2D array to store results of subproblems
        long dp[][] = new long[n][T + 1];

        // Initialize base condition for the first element of the array
        for (int i = 0; i <= T; i++) {
            if (i % arr[0] == 0)
                dp[0][i] = 1;
            // Else condition is automatically fulfilled, as dp array is initialized to zero
        }

        // Fill the dp array using dynamic programming
        for (int ind = 1; ind < n; ind++) {
            for (int target = 0; target <= T; target++) {
                long notTaken = dp[ind - 1][target];

                long taken = 0;
                if (arr[ind] <= target)
                    taken = dp[ind][target - arr[ind]];

                dp[ind][target] = notTaken + taken;
            }
        }

        return dp[n - 1][T];
    }

    public static void main(String args[]) {
        int arr[] = { 1, 2, 3 };
        int target = 4;
        int n = arr.length;

        // Call the countWaysToMakeChange function and print the result
        System.out.println("The total number of ways is " + countWaysToMakeChange(arr, n, target));
    }
}

// 3. Space Optimization Approach

import java.util.*;

class TUF {
    // Function to count the ways to make change
    static long countWaysToMakeChange(int[] arr, int n, int T) {
        // Create an array to store results of subproblems for the previous element
        long[] prev = new long[T + 1];

        // Initialize base condition for the first element of the array
        for (int i = 0; i <= T; i++) {
            if (i % arr[0] == 0)
                prev[i] = 1;
            // Else condition is automatically fulfilled, as prev array is initialized to zero
        }

        // Fill the prev array using dynamic programming
        for (int ind = 1; ind < n; ind++) {
            // Create an array to store results of subproblems for the current element
            long[] cur = new long[T + 1];
            for (int target = 0; target <= T; target++) {
                long notTaken = prev[target];

                long taken = 0;
                if (arr[ind] <= target)
                    taken = cur[target - arr[ind]];

                cur[target] = notTaken + taken;
            }
            prev = cur;
        }

        return prev[T];
    }

    public static void main(String args[]) {
        int arr[] = { 1, 2, 3 };
        int target = 4;
        int n = arr.length;

        // Call the countWaysToMakeChange function and print the result
        System.out.println("The total number of ways is " + countWaysToMakeChange(arr, n, target));
    }
}