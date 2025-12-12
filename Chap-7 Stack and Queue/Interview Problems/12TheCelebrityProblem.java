import java.util.*;

class Solution {
    // Function to find the index of the celebrity
    public int celebrity(int[][] M) {
        // Size of the given matrix
        int n = M.length;
        
        // To store count of people who know person of index i
        int[] knowMe = new int[n];
        
        // To store count of people who the person of index i knows
        int[] Iknow = new int[n];
        
        // Traverse the matrix to calculate knowMe and Iknow
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                
                // If person i knows person j
                if (M[i][j] == 1) {
                    knowMe[j]++;  // Person j is known by person i
                    Iknow[i]++;   // Person i knows person j
                }
            }
        }
        
        // Traverse all persons to find the celebrity
        for (int i = 0; i < n; i++) {
            // If person i knows no one and is known by everyone else
            if (knowMe[i] == n - 1 && Iknow[i] == 0) {
                return i;  // Person i is the celebrity
            }
        }
        
        // Return -1 if no celebrity is found
        return -1;
    }
}

public class Main {
    public static void main(String[] args) {
        // Matrix representing who knows whom
        int[][] M = {
            {0, 1, 1, 0}, 
            {0, 0, 0, 0}, 
            {1, 1, 0, 0}, 
            {0, 1, 1, 0}
        };
        
        // Create an instance of Solution class
        Solution sol = new Solution(); 
        
        // Call function to find the index of celebrity
        int ans = sol.celebrity(M);
        
        // Print the result (index of the celebrity)
        System.out.println("The index of the celebrity is: " + ans);
    }
}


// 2. Optimal
import java.util.*;

class Solution {

    // Function to find the index of the celebrity
    public int celebrity(int[][] M) {
        // Size of the given matrix
        int n = M.length;
        
        // Top and Down pointers for narrowing the possible celebrity
        int top = 0, down = n - 1;
        
        // Traverse for all the people to find potential celebrity
        while (top < down) {
            // If top knows down, top cannot be a celebrity
            if (M[top][down] == 1) {
                top = top + 1;
            }
            // If down knows top, down cannot be a celebrity
            else if (M[down][top] == 1) {
                down = down - 1;
            }
            // If neither knows each other, both are not the celebrity
            else {
                top++;
                down--;
            }
        }
        
        // If top exceeds down, no celebrity is found
        if (top > down) return -1;
        
        // Check if the person pointed by top is a celebrity
        for (int i = 0; i < n; i++) {
            if (i == top) continue; // Skip checking the person itself
            
            // If top knows someone or someone doesn't know top, it's not a celebrity
            if (M[top][i] == 1 || M[i][top] == 0) {
                return -1;
            }
        }
        
        // Return the index of the celebrity
        return top;
    }
}

public class Main {
    public static void main(String[] args) {
        // Input matrix representing the "knows" relationship
        int[][] M = {
            {0, 1, 1, 0}, 
            {0, 0, 0, 0}, 
            {1, 1, 0, 0}, 
            {0, 1, 1, 0}
        };
        
        // Create an instance of the Solution class
        Solution sol = new Solution(); 
        
        // Call the function to find the index of the celebrity
        int ans = sol.celebrity(M);
        
        // Print the result
        System.out.println("The index of the celebrity is: " + ans);
    }
}   