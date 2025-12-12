/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class NodeValue {
    public int maxNode;  // Max value in the subtree
    public int minNode;  // Min value in the subtree
    public int sum;      // Sum of the subtree if it's a BST
    public boolean isBST; // Whether the subtree is a BST

    NodeValue(int minNode, int maxNode, int sum, boolean isBST) {
        this.maxNode = maxNode;
        this.minNode = minNode;
        this.sum = sum;
        this.isBST = isBST;
    }
}

class Solution {
    private int maxSum = 0; // Global variable to track maximum sum of BSTs

    public NodeValue helper(TreeNode root) {
        // Base case: Null node is a valid BST with sum 0
        if (root == null) {
            return new NodeValue(Integer.MAX_VALUE, Integer.MIN_VALUE, 0, true);
        }

        // Recursively process left and right subtrees
        NodeValue left = helper(root.left);
        NodeValue right = helper(root.right);

        // Check if the current subtree is a valid BST
        if (left.isBST && right.isBST && root.val > left.maxNode && root.val < right.minNode) {
            // Calculate the sum of the current subtree
            int currentSum = root.val + left.sum + right.sum;

            // Update the global maximum sum
            maxSum = Math.max(maxSum, currentSum);

            // Return NodeValue for the current subtree
            return new NodeValue(
                Math.min(root.val, left.minNode), // Updated minNode
                Math.max(root.val, right.maxNode), // Updated maxNode
                currentSum, // Sum of the subtree
                true // It is a BST
            );
        }

        // If it's not a BST, return invalid NodeValue
        return new NodeValue(Integer.MIN_VALUE, Integer.MAX_VALUE, 0, false);
    }

    public int maxSumBST(TreeNode root) {
        helper(root);
        return maxSum;
    }
}