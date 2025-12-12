import java.util.*;

// Tree node definition
class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int x) { val = x; }
}
08PostOrderTraversalUsingtwoStack.jav 
// Solution class with postorder function
class Solution {
    public void postorderTraversal(TreeNode root, List<Integer> result) {
        // Base case: if node is null
        if (root == null) return;

        // Traverse left subtree
        postorderTraversal(root.left, result);

        // Traverse right subtree
        postorderTraversal(root.right, result);

        // Add current node value
        result.add(root.val);
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        // Build tree:    1
        //              /   \
        //             2     3
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        // Object of solution
        Solution sol = new Solution();
        List<Integer> result = new ArrayList<>();

        // Call postorder traversal
        sol.postorderTraversal(root, result);

        // Print result
        for (int val : result) System.out.print(val + " ");
    }
}