import java.util.*;

// Tree node definition
class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int x) { val = x; }
}

// Solution class with postorder function
class Solution {
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        if (root == null) return ans;

        Stack<TreeNode> st = new Stack<>();
        TreeNode curr = root;
        TreeNode temp;

        while (curr != null || !st.isEmpty()) {
            if (curr != null) {
                st.push(curr);
                curr = curr.left;
            } else {
                temp = st.peek().right;
                if (temp == null) {
                    temp = st.pop();
                    ans.add(temp.val);
                    // Pop all nodes where right child is already processed
                    while (!st.isEmpty() && temp == st.peek().right) {
                        temp = st.pop();
                        ans.add(temp.val);
                    }
                } else {
                    curr = temp;
                }
            }
        }
        return ans;
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        // Build tree:     1
        //               /   \
        //              2     3
        //             / \   / \
        //            4  5  6  7
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);

        // Object of solution
        Solution sol = new Solution();
        List<Integer> result = sol.postorderTraversal(root);

        // Print result
        System.out.print("Postorder Traversal: ");
        for (int val : result) System.out.print(val + " ");
    }
}
