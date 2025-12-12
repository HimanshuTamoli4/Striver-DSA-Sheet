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

class Solution {
    public TreeNode sortedArrayToBST(int[] nums) {
        return buildBST(nums, 0, nums.length - 1);
    }

    private TreeNode buildBST(int[] nums, int left, int right) {
        if (left > right) {
            return null; // Base case: no elements to include
        }

        int mid = left + (right - left) / 2; // Safe way to find mid
        TreeNode node = new TreeNode(nums[mid]); // Middle element becomes root

        node.left = buildBST(nums, left, mid - 1);  // Build left subtree
        node.right = buildBST(nums, mid + 1, right); // Build right subtree

        return node;
    }
}