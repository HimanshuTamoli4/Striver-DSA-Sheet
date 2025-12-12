import java.util.*;

// TreeNode class for Binary Tree
class TreeNode {
    int val;
    TreeNode left, right;

    // Constructor to initialize the node
    TreeNode(int x) {
        val = x;
        left = right = null;
    }
}

class Solution {
    // Function to get path from root to node with value x
    public boolean getPath(TreeNode root, List<Integer> arr, int x) {
        // Base case: If node is null
        if (root == null)
            return false;

        // Add current node to path
        arr.add(root.val);

        // If current node is the target
        if (root.val == x)
            return true;

        // Recurse into left and right children
        if (getPath(root.left, arr, x) || getPath(root.right, arr, x))
            return true;

        // Backtrack if not found
        arr.remove(arr.size() - 1);
        return false;
    }

    // Function to return the final path vector
    public List<Integer> solve(TreeNode root, int x) {
        // Initialize result list
        List<Integer> arr = new ArrayList<>();

        // If tree is empty
        if (root == null)
            return arr;

        // Call helper function
        getPath(root, arr, x);
        return arr;
    }
}

public class Main {
    public static void main(String[] args) {
        // Construct the tree
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(5);
        root.right = new TreeNode(1);
        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);
        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(8);
        root.left.right.left = new TreeNode(7);
        root.left.right.right = new TreeNode(4);

        // Create solution object
        Solution sol = new Solution();

        // Target node value
        int target = 7;

        // Get path from root to target
        List<Integer> path = sol.solve(root, target);

        // Print the path
        System.out.print("Path from root to node " + target + ": ");
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i));
            if (i < path.size() - 1)
                System.out.print(" -> ");
        }
    }
}