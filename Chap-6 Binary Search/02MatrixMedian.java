// 1. Brute
import java.util.*;

class 02MatrixMedian {
    // Function to find the median of a row-wise sorted matrix
    public int findMedian(int[][] matrix) {

        // Create a list to store all elements
        List<Integer> elements = new ArrayList<>();

        // Traverse each row of the matrix
        for (int[] row : matrix) {

            // Traverse each element in the current row
            for (int val : row) {

                // Add element to list
                elements.add(val);
            }
        }

        // Sort the list of elements
        Collections.sort(elements);

        // Return the middle element (median)
        int n = elements.size();
        return elements.get(n / 2);
    }
}

public class 02MatrixMedian {
    public static void main(String[] args) {
        Solution obj = new Solution();

        // Define the matrix
        int[][] matrix = {
            {1, 3, 5},
            {2, 6, 9},
            {3, 6, 9}
        };

        // Print the median
        System.out.println(obj.findMedian(matrix));
    }
}
// 2.Optimal

import java.util.*;

class 02MatrixMedian {
    // Function to count elements less than or equal to mid in a row
    int countLessEqual(int[] row, int mid) {
        // Binary search in row
        int low = 0, high = row.length;
        while (low < high) {
            int m = (low + high) / 2;
            if (row[m] <= mid) low = m + 1;
            else high = m;
        }
        return low;
    }

    // Function to find the median
    int findMedian(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        // Initialize low and high values
        int low = matrix[0][0];
        int high = matrix[0][cols - 1];
        for (int i = 1; i < rows; i++) {
            low = Math.min(low, matrix[i][0]);
            high = Math.max(high, matrix[i][cols - 1]);
        }

        // Binary search in value range
        while (low < high) {
            int mid = (low + high) / 2;
            int count = 0;

            // Count number of elements ≤ mid
            for (int i = 0; i < rows; i++) {
                count += countLessEqual(matrix[i], mid);
            }

            if (count < (rows * cols + 1) / 2)
                low = mid + 1;
            else
                high = mid;
        }

        // Return the median
        return low;
    }

    public static void main(String[] args) {
        Solution obj = new Solution();
        int[][] matrix = {
            {1, 3, 5},
            {2, 6, 9},
            {3, 6, 9}
        };
        System.out.println("Median: " + obj.findMedian(matrix));
    }
}
