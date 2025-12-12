public class 04Power_Set {
    
}


// 1. Approach 1

import java.util.*;

// Solution class to generate all subsequences using bit manipulation
class Solution {
    // Function to return all subsequences of string s
    public List<String> getSubsequences(String s) {
        // Length of input string
        int n = s.length();

        // Total subsequences = 2^n
        int total = 1 << n;

        // List to store all subsequences
        List<String> subsequences = new ArrayList<>();

        // Iterate over all bit masks from 0 to 2^n - 1
        for (int mask = 0; mask < total; mask++) {
            // Temporary subsequence builder
            StringBuilder subseq = new StringBuilder();

            // Check each bit position in mask
            for (int i = 0; i < n; i++) {
                // If i-th bit of mask is set, include s.charAt(i)
                if ((mask & (1 << i)) != 0) {
                    subseq.append(s.charAt(i));
                }
            }

            // Store the formed subsequence as string
            subsequences.add(subseq.toString());
        }

        // Return all generated subsequences
        return subsequences;
    }
}

public class Main {
    public static void main(String[] args) {
        // Input string
        String s = "abc";

        // Create Solution object
        Solution sol = new Solution();

        // Get all subsequences
        List<String> subsequences = sol.getSubsequences(s);

        // Print all subsequences
        for (String subseq : subsequences) {
            System.out.println("\"" + subseq + "\"");
        }
    }
}

// Approach-2

import java.util.*;

// Solution class to generate all subsequences using recursion
class Solution {
    // Helper recursive method to generate subsequences
    private void helper(String s, int index, StringBuilder current, List<String> result) {
        // Base case: if index reaches string length, add current subsequence to result
        if (index == s.length()) {
            result.add(current.toString());
            return;
        }

        // Exclude current character and recurse
        helper(s, index + 1, current, result);

        // Include current character and recurse
        current.append(s.charAt(index));
        helper(s, index + 1, current, result);

        // Backtrack by removing last character
        current.deleteCharAt(current.length() - 1);
    }

    // Method to return all subsequences of string s
    public List<String> getSubsequences(String s) {
        // List to store all subsequences
        List<String> result = new ArrayList<>();

        // StringBuilder to store current subsequence
        StringBuilder current = new StringBuilder();

        // Start recursion from index 0
        helper(s, 0, current, result);

        // Return list of subsequences
        return result;
    }
}

public class Main {
    public static void main(String[] args) {
        // Input string
        String s = "abc";

        // Create Solution object
        Solution sol = new Solution();

        // Get all subsequences
        List<String> subsequences = sol.getSubsequences(s);

        // Print all subsequences
        for (String subseq : subsequences) {
            System.out.println("\"" + subseq + "\"");
        }
    }
}