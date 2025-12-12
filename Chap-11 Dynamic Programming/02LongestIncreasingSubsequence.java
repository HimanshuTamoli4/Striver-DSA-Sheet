
// 1. Recursiom

class SolutionPureRecursion {

    // Recursive helper to compute LIS length
    private int func(int i, int prevInd, int[] arr) {

        // Base case: reached end of array
        if (i == arr.length) return 0;

        // Option 1: Do not take arr[i]
        int notTake = func(i + 1, prevInd, arr);

        // Option 2: Take arr[i] (only if greater than previous chosen element)
        int take = 0;
        if (prevInd == -1 || arr[i] > arr[prevInd]) {
            take = 1 + func(i + 1, i, arr);
        }

        // Return best
        return Math.max(take, notTake);
    }

    // Main function
    public int LIS(int[] nums) {
        return func(0, -1, nums);
    }
}


// 2. Memoization
import java.util.*;

class 02LongestIncreasingSubsequence {
    // Helper function to find the length of LIS
    private int func(int i, int prevInd, int[] arr, int[][] dp) {
        
        // base case
        if(i == arr.length - 1) {
            if(prevInd == -1 || arr[prevInd] < arr[i]) return 1;
            return 0;
        }
        
        // If subproblem is already calculated
        if(dp[i][prevInd + 1] != -1) return dp[i][prevInd + 1];
        
        // Not Take case
        int notTake = func(i + 1, prevInd, arr, dp);
        
        int take = 0; // Take case
        
        // If no element is chosen till now
        if(prevInd == -1)
            take = func(i + 1, i, arr, dp) + 1;
        
        /* Else the current element can be 
        taken if it is strictly increasing */
        else if(arr[i] > arr[prevInd])
            take = func(i + 1, i, arr, dp) + 1;
        
        // Return the maximum length obtained from both cases
        return dp[i][prevInd + 1] = Math.max(take, notTake);
    }

    /* Function to find the longest increasing 
    subsequence in the given array */
    public int LIS(int[] nums) {
        int n = nums.length;

        // DP array
        int[][] dp = new int[n][n + 1];
        for(int[] row : dp)
            Arrays.fill(row, -1);

        return func(0, -1, nums, dp);
    }
}

class Main {
    public static void main(String[] args) {
        int[] nums = {10, 9, 2, 5, 3, 7, 101, 18};

        // Creating an object of Solution class
        Solution sol = new Solution();
        int lengthOfLIS = sol.LIS(nums);

        System.out.println("The length of the LIS for the given array is: " + lengthOfLIS);
    }
}


// 3. Tabulation
import java.util.*;

class SolutionTabulation {
    public int LIS(int[] arr) {
        int n = arr.length;

        // dp[i][prev+1] = LIS starting from i with prev index = prev
        int[][] dp = new int[n + 1][n + 1];

        // Base case: dp[n][*] = 0 already

        for(int i = n - 1; i >= 0; i--) {
            for(int prev = i - 1; prev >= -1; prev--) {
                
                int notTake = dp[i + 1][prev + 1];

                int take = 0;
                if(prev == -1 || arr[i] > arr[prev])
                    take = 1 + dp[i + 1][i + 1];

                dp[i][prev + 1] = Math.max(take, notTake);
            }
        }

        return dp[0][-1 + 1]; // dp[0][0]
    }
}


// 4. Space Optimization

class SolutionSpaceOpt {
    public int LIS(int[] arr) {
        int n = arr.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);

        int maxLen = 1;

        for(int i = 0; i < n; i++) {
            for(int prev = 0; prev < i; prev++) {
                if(arr[i] > arr[prev]) {
                    dp[i] = Math.max(dp[i], 1 + dp[prev]);
                }
            }
            maxLen = Math.max(maxLen, dp[i]);
        }

        return maxLen;
    }
}


// 5.  Print LIS Using Space-Optimized DP (O(n²))

import java.util.*;

class SolutionPrintLIS {

    public List<Integer> printLIS(int[] arr) {

        int n = arr.length;
        int[] dp = new int[n];      // dp[i] = LIS ending at i
        int[] parent = new int[n]; // parent[i] = previous index in LIS

        Arrays.fill(dp, 1);

        // Every element is its own parent initially
        for (int i = 0; i < n; i++) 
            parent[i] = i;

        int maxLen = 1;
        int lastIndex = 0;

        for (int i = 0; i < n; i++) {
            for (int prev = 0; prev < i; prev++) {

                if (arr[i] > arr[prev] && dp[i] < 1 + dp[prev]) {
                    
                    dp[i] = 1 + dp[prev];
                    parent[i] = prev;
                }
            }

            // Track the length and ending index of the best LIS
            if (dp[i] > maxLen) {
                maxLen = dp[i];
                lastIndex = i;
            }
        }

        // Reconstruct LIS sequence
        List<Integer> lis = new ArrayList<>();
        lis.add(arr[lastIndex]);

        while (parent[lastIndex] != lastIndex) {
            lastIndex = parent[lastIndex];
            lis.add(arr[lastIndex]);
        }

        // Reverse to get correct order
        Collections.reverse(lis);
        return lis;
    }
}


// 6.   Ultra-Optimized LIS (Binary Search) — O(n log n)

import java.util.*;

class SolutionBinarySearch {

    public int LIS(int[] arr) {

        List<Integer> temp = new ArrayList<>();

        for (int num : arr) {

            // If num is greater than last element → append
            if (temp.isEmpty() || num > temp.get(temp.size() - 1)) {
                temp.add(num);
            } 
            else {
                // Otherwise find position using binary search
                int pos = lowerBound(temp, num);
                temp.set(pos, num);
            }
        }

        return temp.size(); // Length of LIS
    }

    // Manual lower bound: first index where list.get(i) >= target
    private int lowerBound(List<Integer> list, int target) {
        int left = 0, right = list.size() - 1;
        int ans = list.size();

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (list.get(mid) >= target) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }
}
