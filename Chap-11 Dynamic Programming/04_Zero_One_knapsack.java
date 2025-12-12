public class 04_Zero_One_knapsack {
    
}


//1. Memoization approach
import java.util.*;

// Class to solve 0/1 Knapsack using memoization
class Solution {
    // Function to compute maximum value
    int knapSackUtil(int ind, int W, int[] wt, int[] val, int[][] dp) {
        // Base case: if only one item left
        if (ind == 0) {
            if (wt[0] <= W) return val[0];
            else return 0;
        }
        // If already computed return it
        if (dp[ind][W] != -1) return dp[ind][W];
        
        // Exclude current item
        int notTaken = knapSackUtil(ind - 1, W, wt, val, dp);
        
        // Include current item if possible
        int taken = Integer.MIN_VALUE;
        if (wt[ind] <= W) 
            taken = val[ind] + knapSackUtil(ind - 1, W - wt[ind], wt, val, dp);
        
        // Store result in dp
        return dp[ind][W] = Math.max(notTaken, taken);
    }

    // Main function to call
    int knapSack(int W, int[] wt, int[] val, int n) {
        int[][] dp = new int[n][W + 1];
        for (int[] row : dp) Arrays.fill(row, -1);
        return knapSackUtil(n - 1, W, wt, val, dp);
    }
}

// Driver class
public class Main {
    public static void main(String[] args) {
        int n = 4, W = 7;
        int[] wt = {1, 3, 4, 5};
        int[] val = {1, 4, 5, 7};
        Solution obj = new Solution();
        System.out.println(obj.knapSack(W, wt, val, n));
    }
}
// 2. Tabulation Approach
import java.util.*;

// Class to solve 0/1 Knapsack using tabulation
class Solution {
    // Function to compute maximum value
    int knapSack(int W, int[] wt, int[] val, int n) {
        // Create dp table of size n x (W+1)
        int[][] dp = new int[n][W + 1];
        
        // Base case: fill first row
        for (int w = wt[0]; w <= W; w++) {
            dp[0][w] = val[0];
        }
        
        // Fill the table row by row
        for (int ind = 1; ind < n; ind++) {
            for (int w = 0; w <= W; w++) {
                // Exclude current item
                int notTaken = dp[ind - 1][w];
                
                // Include current item if possible
                int taken = Integer.MIN_VALUE;
                if (wt[ind] <= w) {
                    taken = val[ind] + dp[ind - 1][w - wt[ind]];
                }
                
                // Store max
                dp[ind][w] = Math.max(notTaken, taken);
            }
        }
        // Final answer
        return dp[n - 1][W];
    }
}

// Driver class
public class Main {
    public static void main(String[] args) {
        int n = 4, W = 7;
        int[] wt = {1, 3, 4, 5};
        int[] val = {1, 4, 5, 7};
        Solution obj = new Solution();
        System.out.println(obj.knapSack(W, wt, val, n));
    }
}

// 3. Space Optimized Approach 

import java.util.*;

// Class to solve 0/1 Knapsack using space optimization
class Solution {
    // Function to compute maximum value
    int knapSack(int W, int[] wt, int[] val, int n) {
        // Create prev array to store previous row values
        int[] prev = new int[W + 1];
        
        // Base case: fill first row
        for (int w = wt[0]; w <= W; w++) {
            prev[w] = val[0];
        }
        
        // Iterate for each item
        for (int ind = 1; ind < n; ind++) {
            // Create current row
            int[] curr = new int[W + 1];
            for (int w = 0; w <= W; w++) {
                // Exclude current item
                int notTaken = prev[w];
                
                // Include current item if possible
                int taken = Integer.MIN_VALUE;
                if (wt[ind] <= w) {
                    taken = val[ind] + prev[w - wt[ind]];
                }
                
                // Store max
                curr[w] = Math.max(notTaken, taken);
            }
            // Update prev row
            prev = curr;
        }
        // Final answer
        return prev[W];
    }
}

// Driver class
public class Main {
    public static void main(String[] args) {
        int n = 4, W = 7;
        int[] wt = {1, 3, 4, 5};
        int[] val = {1, 4, 5, 7};
        Solution obj = new Solution();
        System.out.println(obj.knapSack(W, wt, val, n));
    }
}


// 4. Most Optimized approach

import java.util.*;

class Solution {
    int knapSack(int W, int[] wt, int[] val, int n) {

        int[] dp = new int[W + 1];

        // Base case for first item
        for (int w = wt[0]; w <= W; w++) {
            dp[w] = val[0];
        }

        // Process items 1 to n-1
        for (int ind = 1; ind < n; ind++) {

            // IMPORTANT: iterate weights from RIGHT to LEFT
            for (int w = W; w >= 0; w--) {

                int notTaken = dp[w];

                int taken = Integer.MIN_VALUE;
                if (wt[ind] <= w) {
                    taken = val[ind] + dp[w - wt[ind]];
                }

                dp[w] = Math.max(notTaken, taken);
            }
        }

        return dp[W];
    }
}

public class Main {
    public static void main(String[] args) {
        int n = 4, W = 7;
        int[] wt = {1, 3, 4, 5};
        int[] val = {1, 4, 5, 7};

        Solution obj = new Solution();
        System.out.println(obj.knapSack(W, wt, val, n));  // prints 9
    }
}
