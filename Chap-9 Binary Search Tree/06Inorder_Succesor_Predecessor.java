class Node {
    int key;
    Node left, right;

    public Node(int item) {
        key = item;
        left = right = null;
    }
}

class BST {
    Node root;

    // Function to find inorder predecessor of given key
    public Node findPredecessor(Node root, int key) {
        Node predecessor = null;
        while (root != null) {
            if (key <= root.key) {
                root = root.left; // move left if key is smaller or equal
            } else {
                predecessor = root; // possible predecessor
                root = root.right;
            }
        }
        return predecessor;
    }

    // Function to find inorder successor of given key
    public Node findSuccessor(Node root, int key) {
        Node successor = null;
        while (root != null) {
            if (key >= root.key) {
                root = root.right; // move right if key is greater or equal
            } else {
                successor = root; // possible successor
                root = root.left;
            }
        }
        return successor;
    }

    // Utility to insert a new key in BST
    public Node insert(Node node, int key) {
        if (node == null)
            return new Node(key);

        if (key < node.key)
            node.left = insert(node.left, key);
        else if (key > node.key)
            node.right = insert(node.right, key);

        return node;
    }

    public void insert(int key) {
        root = insert(root, key);
    }
}

public class Main {
    public static void main(String[] args) {
        BST tree = new BST();
        int[] keys = {50, 30, 20, 40, 70, 60, 80};
        for (int key : keys)
            tree.insert(key);

        int key = 65;

        Node predecessor = tree.findPredecessor(tree.root, key);
        Node successor = tree.findSuccessor(tree.root, key);

        System.out.println("Key: " + key);
        System.out.println("Inorder Predecessor: " + (predecessor != null ? predecessor.key : "None"));
        System.out.println("Inorder Successor: " + (successor != null ? successor.key : "None"));
    }
}
