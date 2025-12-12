public class 03LongestCommonSubsequence {
    
}

// 1. Memoization

import java.util.*;

// Class containing the LCS logic
class Solution {
    /* Function to find the length of the
       Longest Common Subsequence (LCS) */
    private int func(String s1, String s2, int ind1, int ind2, int[][] dp) {
        // Base case: if either string is exhausted
        if (ind1 < 0 || ind2 < 0)
            return 0;
 
        // If result already calculated, return it
        if (dp[ind1][ind2] != -1)
            return dp[ind1][ind2];

        // If characters match, increment LCS length
        if (s1.charAt(ind1) == s2.charAt(ind2))
            return dp[ind1][ind2] = 1 + func(s1, s2, ind1 - 1, ind2 - 1, dp);
        else
            // Otherwise, skip one char from either string and take max
            return dp[ind1][ind2] =
                Math.max(func(s1, s2, ind1, ind2 - 1, dp),
                         func(s1, s2, ind1 - 1, ind2, dp));
    }

    /* Public function to calculate the LCS length */
    public int lcs(String str1, String str2) {
        int n = str1.length();
        int m = str2.length();

        // DP table initialized to -1
        int[][] dp = new int[n][m];
        for (int[] row : dp)
            Arrays.fill(row, -1);

        // Compute result
        return func(str1, str2, n - 1, m - 1, dp);
    }
}

// Separate Main class for running the code
class Main {
    public static void main(String[] args) {
        String s1 = "acd";
        String s2 = "ced";
        
        // Create Solution instance
        Solution sol = new Solution();
        
        // Call LCS function and print result
        System.out.println("The Length of Longest Common Subsequence is " + sol.lcs(s1, s2));
    }
}

    // 2. Tabulation 

    import java.util.*;

    // Class containing LCS logic
    class Solution {
        /* Function to calculate the length
        of the Longest Common Subsequence */
        public int lcs(String str1, String str2) {
            int n = str1.length();
            int m = str2.length();
            
            // DP table of size (n+1) x (m+1)
            int[][] dp = new int[n + 1][m + 1];
            
            // Initialize base cases (first row and column to 0)
            for (int i = 0; i <= n; i++) {
                dp[i][0] = 0;
            }
            for (int i = 0; i <= m; i++) {
                dp[0][i] = 0;
            }

            // Fill the DP table
            for (int ind1 = 1; ind1 <= n; ind1++) {
                for (int ind2 = 1; ind2 <= m; ind2++) {
                    
                    // Characters match → take diagonal + 1
                    if (str1.charAt(ind1 - 1) == str2.charAt(ind2 - 1))
                        dp[ind1][ind2] = 1 + dp[ind1 - 1][ind2 - 1]; 
                    // Characters don't match → take max from left or above
                    else
                        dp[ind1][ind2] = Math.max(dp[ind1 - 1][ind2], dp[ind1][ind2 - 1]); 
                }
            }
            
            // Result is in dp[n][m]
            return dp[n][m]; 
        }
    }

    // Separate Main class for execution
    class Main {
        public static void main(String[] args) {
            String s1 = "acd";
            String s2 = "ced";
            
            // Create Solution instance
            Solution sol = new Solution();
            
            // Output the LCS length
            System.out.println("The Length of Longest Common Subsequence is " + sol.lcs(s1, s2));
        }
    }


// 3. Printing LCS 
import java.util.*;

class Solution {
    // Function to calculate and print the LCS
    public String lcs(String str1, String str2) {
        int n = str1.length();
        int m = str2.length();

        int[][] dp = new int[n + 1][m + 1];

        // Fill DP table
        for (int ind1 = 1; ind1 <= n; ind1++) {
            for (int ind2 = 1; ind2 <= m; ind2++) {
                if (str1.charAt(ind1 - 1) == str2.charAt(ind2 - 1))
                    dp[ind1][ind2] = 1 + dp[ind1 - 1][ind2 - 1];
                else
                    dp[ind1][ind2] = Math.max(dp[ind1 - 1][ind2], dp[ind1][ind2 - 1]);
            }
        }

        // Now backtrack to build the LCS string
        int i = n, j = m;
        StringBuilder sb = new StringBuilder();

        while (i > 0 && j > 0) {
            if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                // Character is part of LCS
                sb.append(str1.charAt(i - 1));
                i--;
                j--;
            } else {
                // Move in direction of larger value
                if (dp[i - 1][j] > dp[i][j - 1])
                    i--;
                else
                    j--;
            }
        }

        // Reverse the built string because we built it backwards
        return sb.reverse().toString();
    }

    // Only prints the length (if needed)
    public int lcsLength(String str1, String str2) {
        return lcs(str1, str2).length();
    }
}
    

// 4. Space Optimized Approach

import java.util.*;

// Class containing LCS logic
class Solution {
    /* Function to calculate the length
       of the Longest Common Subsequence (Space Optimized) */
    public int lcs(String str1, String str2) {
        int n = str1.length();
        int m = str2.length();
        
        // Arrays to store previous and current row of DP table
        int[] prev = new int[m + 1];
        int[] cur = new int[m + 1];

        // Base case already handled by arrays initialized to 0
        for (int ind1 = 1; ind1 <= n; ind1++) {
            for (int ind2 = 1; ind2 <= m; ind2++) {
                // If characters match → diagonal + 1
                if (str1.charAt(ind1 - 1) == str2.charAt(ind2 - 1))
                    cur[ind2] = 1 + prev[ind2 - 1];
                // Else → take max from top or left
                else
                    cur[ind2] = Math.max(prev[ind2], cur[ind2 - 1]);
            }
            // Copy current row to previous row for next iteration
            System.arraycopy(cur, 0, prev, 0, m + 1);
        }
        
        // Result is in prev[m]
        return prev[m];
    }
}

// Separate Main class for execution
class Main {
    public static void main(String[] args) {
        String s1 = "acd";
        String s2 = "ced";
        
        // Create Solution instance
        Solution sol = new Solution();
        
        // Output LCS length
        System.out.println("The Length of Longest Common Subsequence is " + sol.lcs(s1, s2));
    }
}
