// Brute Force Approach

import java.util.Scanner;

class Solution {
    public int countPaths(int i, int j, int n, int m) {
        if (i == (n - 1) && j == (m - 1)) {
            return 1;
        }
        if (i >= n || j >= m) {
            return 0;
        }
        return countPaths(i + 1, j, n, m) + countPaths(i, j + 1, n, m);
    }

    public int uniquePaths(int m, int n) {
        return countPaths(0, 0, m, n);
    }
}

public class Main {
    public static void main(String[] args) {
        Solution obj = new Solution();
        int totalCount = obj.uniquePaths(3, 7);
        System.out.println("The total number of Unique Paths are " + totalCount);
    }
}

// 2. Better 


 // 3.  optimal 
 class Solution {
    public int uniquePaths(int m, int n) {
            int N = n + m - 2;
            int r = m - 1; 
            double res = 1;
            
            for (int i = 1; i <= r; i++)
                res = res * (N - r + i) / i;
            return (int)res;
    }
}