
import java.util.*;

class 23Largest_Number {
    public String largestNumber(int[] nums) {
        // Convert all numbers to strings
        String[] arr = new String[nums.length];
        for (int i = 0; i < nums.length; i++) {
            arr[i] = String.valueOf(nums[i]);
        }

        // Custom comparator: order by which concatenation yields a larger string
        Arrays.sort(arr, new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                String ab = a + b;
                String ba = b + a;

                // Descending order: if ab > ba, a should come before b
                for (int i = 0; i < ab.length(); i++) {
                    char ca = ab.charAt(i), cb = ba.charAt(i);
                    if (ca != cb) return cb - ca; // reverse for descending
                }
                return 0;
            }
        });

        // If the highest value is "0", the whole number is "0"
        if (arr[0].equals("0")) return "0";

        // Build the result
        StringBuilder sb = new StringBuilder();
        for (String s : arr) sb.append(s);
        return sb.toString();
    }
}