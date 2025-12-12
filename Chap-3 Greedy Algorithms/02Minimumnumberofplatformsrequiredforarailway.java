// 1. Brute

class Solution {
    
    // Function to count minimum platforms needed
    public int countPlatforms(int n, int[] arr, int[] dep) {
        
        // Initialize answer to 1
        int ans = 1;

        // Loop over all arrival times
        for (int i = 0; i < n; i++) {

            // Initialize count of overlapping intervals
            int count = 1;

            // Check overlap with every other train
            for (int j = i + 1; j < n; j++) {

                // Check if there is overlap between train i and j
                if ((arr[i] >= arr[j] && arr[i] <= dep[j]) ||
                    (arr[j] >= arr[i] && arr[j] <= dep[i])) {
                    count++;
                }
            }

            // Update maximum platform count
            ans = Math.max(ans, count);
        }

        return ans;
    }
}

public class Main {
    public static void main(String[] args) {

        int[] arr = {900, 945, 955, 1100, 1500, 1800};
        int[] dep = {920, 1200, 1130, 1150, 1900, 2000};
        int n = arr.length;

        // Create Solution object and call function
        Solution obj = new Solution();
        System.out.println("Minimum number of Platforms required " +
            obj.countPlatforms(n, arr, dep));
    }
}

// 2. Optimal

import java.util.Arrays;

class Solution {
    // Function to find minimum platforms required
    public int countPlatforms(int n, int[] arr, int[] dep) {
        // Sort both arrays
        Arrays.sort(arr);
        Arrays.sort(dep);

        // Initialize counters and pointers
        int platforms = 1;
        int result = 1;
        int i = 1, j = 0;

        // Traverse both arrays
        while (i < n && j < n) {
            // If next train arrives before current one departs
            if (arr[i] <= dep[j]) {
                // One more platform needed
                platforms++;
                i++;
            } else {
                // One train departs, platform freed
                platforms--;
                j++;
            }

            // Update maximum required platforms
            result = Math.max(result, platforms);
        }

        return result;
    }
}

public class Main {
    public static void main(String[] args) {
        int[] arr = {900, 945, 955, 1100, 1500, 1800};
        int[] dep = {920, 1200, 1130, 1150, 1900, 2000};
        int n = arr.length;

        Solution obj = new Solution();
        System.out.println("Minimum number of Platforms required " +
            obj.countPlatforms(n, arr, dep));
    }
}