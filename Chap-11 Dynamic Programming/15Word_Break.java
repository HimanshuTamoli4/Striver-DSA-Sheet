public class 15Word_Break {
    
}




// 1. recursion

import java.util.*;

class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> wordSet = new HashSet<>(wordDict);
        return solve(0, s, wordSet);
    }

    private boolean solve(int index, String s, Set<String> wordSet) {
        if (index == s.length()) return true;

        for (int i = index + 1; i <= s.length(); i++) {
            if (wordSet.contains(s.substring(index, i))) {
                if (solve(i, s, wordSet)) {
                    return true;
                }
            }
        }
        return false;

    }
}


//2. Memoization

import java.util.*;

class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> wordSet = new HashSet<>(wordDict);
        int n = s.length();
        int[] dp = new int[n]; // -1 = unvisited, 0 = false, 1 = true
        Arrays.fill(dp, -1);
        return solve(0, s, wordSet, dp);
    }

    private boolean solve(int index, String s, Set<String> wordSet, int[] dp) {
        if (index == s.length()) return true;
        if (dp[index] != -1) return dp[index] == 1;

        for (int i = index + 1; i <= s.length(); i++) {
            if (wordSet.contains(s.substring(index, i))) {
                if (solve(i, s, wordSet, dp)) {
                    dp[index] = 1;
                    return true;
                }
            }
        }

        dp[index] = 0;
        return false;
    }
}


// 3. Tabulation
import java.util.*;

class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> wordSet = new HashSet<>(wordDict); // Convert to set for O(1) lookup
        int n = s.length();

        boolean[] dp = new boolean[n + 1]; // dp[i] = true if s[0:i] is breakable
        dp[0] = true; // Empty string is breakable

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && wordSet.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }

        return dp[n];
    }
}
