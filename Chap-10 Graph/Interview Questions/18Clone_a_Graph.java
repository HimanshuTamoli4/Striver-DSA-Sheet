/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
        public Node dfs(Node cur, Map<Node, Node> mp) {
        // Create a new clone node with the same value as the current node.
        Node clone = new Node(cur.val);
        // Store the mapping from the original node to its clone in the HashMap.
        mp.put(cur, clone);

        // Iterate through all neighbors o  f the current original node.
        for (Node it : cur.neighbors) {
            // Check if the neighbor has already been cloned (i.e., exists in the map).
            if (mp.containsKey(it)) {
                // If it's already cloned, add the existing cloned neighbor to the current clone's neighbors list.
                clone.neighbors.add(mp.get(it));
            } else {
                // If the neighbor has not been cloned, recursively call dfs on it
                // and add the newly created clone of the neighbor to the current clone's neighbors list.
                clone.neighbors.add(dfs(it, mp));
            }
        }
        // Return the completely cloned node (with its value and all its cloned neighbors).
        return clone;
    }
    public Node cloneGraph(Node node) {
          Map<Node, Node> mp = new HashMap<>();

        // Base case: If the input node is null, there's nothing to clone, so return null.
        if (node == null) {
            return null;
        }

        // Base case: If the input node has no neighbors (it's an isolated node),
        // just create a new node with the same value and return it.
        // No need for DFS as there are no neighbors to traverse.
        if (node.neighbors.isEmpty()) {
            return new Node(node.val);
        }

        // For a non-null node with neighbors, start the DFS traversal
        // to clone the graph recursively.
        return dfs(node, mp);
    }
}