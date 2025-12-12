// 1. Brute
import java.util.*;

class Solution {

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        
        // Create a list to store merged sorted elements
        List<Integer> merged = new ArrayList<>();
        
        // Initialize two pointers to traverse both arrays
        int i = 0, j = 0;

        // Merge both arrays into the merged list in sorted order
        while (i < nums1.length && j < nums2.length) {
            // If element in nums1 is smaller, add to merged
            if (nums1[i] < nums2[j])
                merged.add(nums1[i++]);
            else
                merged.add(nums2[j++]);
        }

        // Add any remaining elements from nums1
        while (i < nums1.length)
            merged.add(nums1[i++]);

        // Add any remaining elements from nums2
        while (j < nums2.length)
            merged.add(nums2[j++]);

        // Find the size of the merged array
        int n = merged.size();

        // If size is odd, return the middle element
        if (n % 2 == 1)
            return merged.get(n / 2);

        // If size is even, return the average of the two middle elements
        return (merged.get(n / 2 - 1) + merged.get(n / 2)) / 2.0;
    }
}

public class Main {

    public static void main(String[] args) {
        
        // Create object of Solution class
        Solution sol = new Solution();

        // Define two input sorted arrays
        int[] nums1 = {1, 3};
        int[] nums2 = {2};

        // Call function to get median
        double median = sol.findMedianSortedArrays(nums1, nums2);

        // Print the median result
        System.out.println(median);
    }
}
// 2. Better
import java.util.*;

class Solution {

    // Function to find the median
    public static double median(int[] a, int[] b) {

        // Get sizes of both arrays
        int n1 = a.length, n2 = b.length;

        // Total size
        int n = n1 + n2;

        // Median indices
        int ind2 = n / 2;
        int ind1 = ind2 - 1;

        // Initialize pointers and values
        int cnt = 0, i = 0, j = 0;
        int ind1el = -1, ind2el = -1;

        // Merge step to find median
        while (i < n1 && j < n2) {
            if (a[i] < b[j]) {
                if (cnt == ind1) ind1el = a[i];
                if (cnt == ind2) ind2el = a[i];
                i++;
            } else {
                if (cnt == ind1) ind1el = b[j];
                if (cnt == ind2) ind2el = b[j];
                j++;
            }
            cnt++;
        }

        // Remaining elements in a
        while (i < n1) {
            if (cnt == ind1) ind1el = a[i];
            if (cnt == ind2) ind2el = a[i];
            cnt++;
            i++;
        }

        // Remaining elements in b
        while (j < n2) {
            if (cnt == ind1) ind1el = b[j];
            if (cnt == ind2) ind2el = b[j];
            cnt++;
            j++;
        }

        // Return median
        if (n % 2 == 1) return (double) ind2el;
        return (ind1el + ind2el) / 2.0;
    }
}

public class Main {
    public static void main(String[] args) {

        // Input arrays
        int[] a = {1, 4, 7, 10, 12};
        int[] b = {2, 3, 6, 15};

        // Output the result
        System.out.printf("The median is %.1f\n", Solution.median(a, b));
    }
}
// 3. Optimal

import java.util.*;

class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;
        int n = n1+n2;
        if(n1>n2) return findMedianSortedArrays(nums2,nums1);
        int low = 0;
        int high = n1;
        int left = (n1+n2+1)/2;
        while(low<=high){
           int mid1 = (low+high)/2;
           int mid2 = left-mid1;
            int l1 = (mid1 > 0) ? nums1[mid1 - 1] : Integer.MIN_VALUE;
            int l2 = (mid2 > 0) ? nums2[mid2 - 1] : Integer.MIN_VALUE;
            int r1 = (mid1 < n1) ? nums1[mid1] : Integer.MAX_VALUE;
            int r2 = (mid2 < n2) ? nums2[mid2] : Integer.MAX_VALUE;
         if (l1 <= r2 && l2 <= r1) {
            if (n % 2 == 1) return Math.max(l1, l2);
                else return ((double) (Math.max(l1, l2) + Math.min(r1, r2))) / 2.0;
            } else if (l1 > r2) high = mid1 - 1;
            else low = mid1 + 1;
        }
     return 0;   
    }
}