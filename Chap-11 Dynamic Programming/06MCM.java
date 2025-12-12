// Recursive approach

import.java.util.*;
class Solution {
    // Function to find the minimum multiplication cost
    public int matrixChainOrder(int[] arr, int i, int j) {
        // Base case: if only one matrix is present, no multiplication needed
        if (i == j) return 0;

        // Initialize minimum cost as very large
        int minCost = Integer.MAX_VALUE;

        // Try all possible partitions
        for (int k = i; k < j; k++) {
            // Cost of multiplying matrices from i to k
            int cost1 = matrixChainOrder(arr, i, k);
                                                          
            // Cost of multiplying matrices from k+1 to j
            int cost2 = matrixChainOrder(arr, k + 1, j);
                          
            // Cost of multiplying the two resulting matrices
            int costMultiply = arr[i - 1] * arr[k] * arr[j];
                 
            // Total cost for this partition
            int total = cost1 + cost2 + costMultiply;

            // Update minimum
            minCost = Math.min(minCost, total);
        }

        return minCost;
    }
}

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] arr = {40, 20, 30, 10, 30};
        int n = arr.length;

        System.out.println("Minimum number of multiplications is: "
                + sol.matrixChainOrder(arr, 1, n - 1));
    }
}

// 2. Memoization

import.java.util.*;
class Solution {
    // Recursive function with memoization
    public int solve(int[] arr, int i, int j, int[][] dp) {
        // Base case: only one matrix, no multiplication
        if (i == j) return 0;

        // If already computed, return from dp
        if (dp[i][j] != -1) return dp[i][j];

        int minCost = Integer.MAX_VALUE;

        // Try every partition
        for (int k = i; k < j; k++) {
            int cost1 = solve(arr, i, k, dp);
            int cost2 = solve(arr, k + 1, j, dp);
            int costMultiply = arr[i - 1] * arr[k] * arr[j];

            int total = cost1 + cost2 + costMultiply;
            minCost = Math.min(minCost, total);
        }

        return dp[i][j] = minCost;
    }

    public int matrixChainOrder(int[] arr) {
        int n = arr.length;
        int[][] dp = new int[n][n];

        // Initialize dp with -1
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = -1;
            }
        }
        return solve(arr, 1, n - 1, dp);
    }
}

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] arr = {40, 20, 30, 10, 30};
        System.out.println("Minimum number of multiplications is: "
                + sol.matrixChainOrder(arr));
    }
}

// 3. Tabulation (Bottom-Up DP)

import java.util.*;

class Solution {

    public int matrixChainOrder(int[] arr) {
        int n = arr.length;

        // dp[i][j] = minimum cost to multiply matrices from i to j
        int[][] dp = new int[n][n];

        // cost is zero when multiplying one matrix (i == j)
        for (int i = 1; i < n; i++) {
            dp[i][i] = 0;
        }

        // L = chain length
        for (int i = n-1;i>=1; i--) {  // L = length of chain
            for (int j = i+1; j < n ; j++) {
       
                dp[i][j] = Integer.MAX_VALUE;

                // try partition at k
                for (int k = i; k < j; k++) {
                    int cost = dp[i][k] + dp[k + 1][j] + arr[i - 1] * arr[k] * arr[j];
                    dp[i][j] = Math.min(dp[i][j], cost);
                }
            }
        }

        return dp[1][n - 1];
    }
}

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] arr = {40, 20, 30, 10, 30};
        System.out.println("Minimum number of multiplications is: "
                + sol.matrixChainOrder(arr));
    }
}
