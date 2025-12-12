import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

// Node class for the binary tree
class Node {
    int data;
    Node left;
    Node right;

    // Constructor to initialize
    // the node with a value
    Node(int val) {
        data = val;
        left = null;
        right = null;
    }
}

public class BinaryTreeInorderTraversalIterative {

    // Function to perform iterative inorder traversal
    // of the tree and return the resulting list
    public static List<Integer> inOrder(Node root) {
        // Create an empty list to store inorder traversal values
        List<Integer> arr = new ArrayList<>();

        // Create a stack to store nodes
        Stack<Node> stack = new Stack<>();

        // Start with the root node
        Node curr = root;

        // Traverse the binary tree
        while (curr != null || !stack.isEmpty()) {
            // Reach the leftmost node of the current node
            while (curr != null) {
                // Push the current node to stack
                // before traversing its left subtree
                stack.push(curr);
                curr = curr.left;
            }

            // Current node must be null at this point
            // Pop the top node from the stack
            curr = stack.pop();

            // Add the node's value to the result list
            arr.add(curr.data);

            // Move to the right subtree
            curr = curr.right;
        }

        // Return the resulting list
        return arr;
    }

    // Main function
    public static void main(String[] args) {
        // Creating a sample binary tree
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);

        // Getting inorder traversal (iterative)
        List<Integer> result = inOrder(root);

        // Displaying the inorder traversal result
        System.out.print("Inorder Traversal (Iterative): ");
        for (int val : result) {
            System.out.print(val + " ");
        }
        System.out.println();
    }
}
