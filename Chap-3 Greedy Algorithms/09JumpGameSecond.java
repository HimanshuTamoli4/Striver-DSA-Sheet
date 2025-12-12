// 1 Brute

// Class to define the solution logic
class Solution {
    // Main jump function
    public int jump(int[] nums) {
        return minJumps(nums, 0);
    }

    // Helper method to recursively calculate the minimum number of jumps
    private int minJumps(int[] nums, int position) {
        // If current position is at or beyond the last index
        if (position >= nums.length - 1) return 0;

        // If stuck at a 0
        if (nums[position] == 0) return Integer.MAX_VALUE;

        int minStep = Integer.MAX_VALUE;

        // Try every jump from 1 to nums[position]
        for (int jump = 1; jump <= nums[position]; jump++) {
            int subResult = minJumps(nums, position + jump);
            if (subResult != Integer.MAX_VALUE) {
                minStep = Math.min(minStep, 1 + subResult);
            }
        }

        return minStep;
    }
}

// Driver class with main method
public class JumpGame {
    public static void main(String[] args) {
        int[] nums = {2, 3, 1, 1, 4};

        Solution sol = new Solution();
        System.out.println("Minimum number of jumps: " + sol.jump(nums));
    }
}


// 2. Better 

import java.util.*;

class Solution {
     // Function to compute the minimum number of jumps to reach the last index
    public int jump(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];

        // Fill dp array with max value
        Arrays.fill(dp, Integer.MAX_VALUE);

        // Start index requires 0 jumps
        dp[0] = 0;

        // Traverse all indices
        for (int i = 0; i < n; i++) {
            for (int j = 1; j <= nums[i] && i + j < n; j++) {
                dp[i + j] = Math.min(dp[i + j], dp[i] + 1);
            }
        }

        // Return min jumps to reach end
        return dp[n - 1];
    }
}
// Driver Code
public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] nums = {2, 3, 1, 1, 4};
        System.out.println("Minimum jumps: " + sol.jump(nums));
    }
}


// 3. Optimal

import java.util.*;

class Solution {
     // Function to compute the minimum number of jumps to reach the last index
    public int jump(int[] nums) {
        // Initialize jumps and range trackers
        int jumps = 0;
        int currentEnd = 0;
        int farthest = 0;

        // Loop through array up to second last index
        for (int i = 0; i < nums.length - 1; i++) {
            // Update the farthest index we can reach
            farthest = Math.max(farthest, i + nums[i]);

            // If current index reaches the end of current range
            if (i == currentEnd) {
                // Increment jump count
                jumps++;

                // Update range to the farthest index
                currentEnd = farthest;
            }
        }

        // Return the total number of jumps
        return jumps;
    }
}
// Driver Code
public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] nums = {2, 3, 1, 1, 4};

        System.out.println("Minimum jumps required: " + sol.jump(nums));
    }
}
