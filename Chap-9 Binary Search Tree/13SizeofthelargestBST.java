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
    public int maxNode;   // Max value in the subtree
    public int minNode;   // Min value in the subtree
    public int size;      // Size (number of nodes) of the subtree if it's a BST
    public boolean isBST; // Whether the subtree is a BST

    NodeValue(int minNode, int maxNode, int size, boolean isBST) {
        this.maxNode = maxNode;
        this.minNode = minNode;
        this.size = size;
        this.isBST = isBST;
    }
}

class Solution {
    private int maxSize = 0; // Global variable to track the size of the largest BST

    public NodeValue helper(TreeNode root) {
        // Base case: Null node is a valid BST with size 0
        if (root == null) {
            return new NodeValue(Integer.MAX_VALUE, Integer.MIN_VALUE, 0, true);
        }

        // Recursively process left and right subtrees
        NodeValue left = helper(root.left);
        NodeValue right = helper(root.right);

        // Check if the current subtree is a valid BST
        if (left.isBST && right.isBST && root.val > left.maxNode && root.val < right.minNode) {
            // Calculate the size of the current BST subtree
            int currentSize = 1 + left.size + right.size;

            // Update the global maximum size
            maxSize = Math.max(maxSize, currentSize);

            // Return NodeValue for the current subtree
            return new NodeValue(
                Math.min(root.val, left.minNode),  // Updated minNode
                Math.max(root.val, right.maxNode), // Updated maxNode
                currentSize,                       // Size of the BST subtree
                true                               // It is a BST
            );
        }

        // If it's not a BST, return invalid NodeValue
        return new NodeValue(Integer.MIN_VALUE, Integer.MAX_VALUE, 0, false);
    }

    public int largestBSTSubtree(TreeNode root) {
        helper(root);
        return maxSize;
    }
}
