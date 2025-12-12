
// 1. Recursion

import java.util.*;

// Solution class to compute minimum cost to cut a stick
class Solution {
    // Recursive function to find the minimum cost to cut between indices i and j in cuts
    public int findMinimumCost(int i, int j, List<Integer> cuts) {
        // Base case: no cuts to consider
        if (i > j) {
            return 0;
        }

        int mini = Integer.MAX_VALUE;

        // Try cutting at every position between i and j
        for (int ind = i; ind <= j; ind++) {
            // Cost of making the current cut plus
            // cost of cutting left and right sub-segments recursively
            int ans = cuts.get(j + 1) - cuts.get(i - 1) +
                      findMinimumCost(i, ind - 1, cuts) +
                      findMinimumCost(ind + 1, j, cuts);

            // Update minimum cost
            mini = Math.min(mini, ans);
        }

        return mini;
    }

    // Function to calculate minimum total cost to cut the stick
    public int minimumCost(int n, List<Integer> cuts) {
        // Add the two ends of the stick to the cuts list
        cuts.add(n);
        cuts.add(0);
        Collections.sort(cuts);

        // Compute the minimum cost to make all cuts between indices 1 and cuts.size()-2
        return findMinimumCost(1, cuts.size() - 2, cuts);
    }
}

public class Main {
    public static void main(String[] args) {
        List<Integer> cuts = new ArrayList<>(Arrays.asList(3, 5, 1, 4));
        int n = 7;

        Solution sol = new Solution();
        System.out.println("The minimum cost incurred is: " + sol.minimumCost(n, cuts));
    }
}

// 2. Memoization

import java.util.*;

// Solution class to compute minimum cost to cut a stick using memoization
class Solution {
    // Recursive function with memoization to find minimum cost between indices i and j in cuts
    public int findMinimumCost(int i, int j, List<Integer> cuts, int[][] dp) {
        // Base case: no cuts to consider
        if (i > j) {
            return 0;
        }

        // Return precomputed result if available
        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        int mini = Integer.MAX_VALUE;

        // Try cutting at every position between i and j
        for (int ind = i; ind <= j; ind++) {
            // Cost of making current cut plus left and right subproblems
            int ans = cuts.get(j + 1) - cuts.get(i - 1) +
                      findMinimumCost(i, ind - 1, cuts, dp) +
                      findMinimumCost(ind + 1, j, cuts, dp);

            // Update minimum cost
            mini = Math.min(mini, ans);
        }

        // Store and return minimum cost found
        return dp[i][j] = mini;
    }

    // Function to calculate minimum total cost to cut the stick
    public int minimumCost(int n, List<Integer> cuts) {
        // Add the two ends of the stick to the cuts list
        cuts.add(n);
        cuts.add(0);
        Collections.sort(cuts);

        int c = cuts.size() - 2; // number of cuts excluding ends

        // Create DP table initialized with -1
        int[][] dp = new int[c + 2][c + 2];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        // Compute minimum cost to make all cuts between indices 1 and c
        return findMinimumCost(1, c, cuts, dp);
    }
}

public class Main {
    public static void main(String[] args) {
        List<Integer> cuts = new ArrayList<>(Arrays.asList(3, 5, 1, 4));
        int n = 7;

        Solution sol = new Solution();
        System.out.println("The minimum cost incurred is: " + sol.minimumCost(n, cuts));
    }
}


// 3. Tabulation


import java.util.*;

// Solution class to compute minimum cost to cut a stick using tabulation (bottom-up DP)
class Solution {
    // Function to calculate minimum total cost to cut the stick using tabulation
    public int minimumCost(int n, List<Integer> cuts) {
        // Add the two ends of the stick to the cuts list
        cuts.add(n);
        cuts.add(0);
        Collections.sort(cuts);

        int c = cuts.size() - 2; // number of cuts excluding ends

        // Create DP table initialized with 0
        int[][] dp = new int[c + 2][c + 2];

        // Fill DP table for all segments
        for (int i = c; i >= 1; i--) {
            for (int j = i; j <= c; j++) {
                int mini = Integer.MAX_VALUE;

                // Try making a cut at every position between i and j
                for (int ind = i; ind <= j; ind++) {
                    // Cost of current cut plus left and right subproblems
                    int ans = cuts.get(j + 1) - cuts.get(i - 1) + dp[i][ind - 1] + dp[ind + 1][j];

                    // Update minimum cost
                    mini = Math.min(mini, ans);
                }

                // Store minimum cost in DP table
                dp[i][j] = mini;
            }
        }

        // Return minimum cost to cut between indices 1 and c
        return dp[1][c];
    }
}

public class Main {
    public static void main(String[] args) {
        List<Integer> cuts = new ArrayList<>(Arrays.asList(3, 5, 1, 4));
        int n = 7;

        Solution sol = new Solution();
        System.out.println("The minimum cost incurred is: " + sol.minimumCost(n, cuts));
    }
}