public class 04Cycle_directedGraph_DFS {
    
   // Function to detect cycle in directed graph
    public static boolean isCyclic(int V, List<List<Integer>> adj) {
        boolean[] vis = new boolean[V];       // visited array
        boolean[] dfsVis = new boolean[V];    // recursion stack array

        // Check for every component
        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                if (dfsCheck(i, adj, vis, dfsVis))
                    return true;
            }
        }
        return false;
    }

    // DFS to detect cycle
    private static boolean dfsCheck(int node, List<List<Integer>> adj, boolean[] vis, boolean[] dfsVis) {
        vis[node] = true;
        dfsVis[node] = true;  // mark this node in recursion stack

        // Visit all neighbours
        for (int neighbor : adj.get(node)) {

            // If neighbor not visited, dfs recursively
            if (!vis[neighbor]) {
                if (dfsCheck(neighbor, adj, vis, dfsVis))
                    return true;
            }
            // If visited AND currently in recursion stack → cycle found
            else if (dfsVis[neighbor]) {
                return true;
            }
        }

        dfsVis[node] = false; // remove from recursion stack before backtracking
        return false;
    }

    public static void main(String[] args) {
        int V = 4;  // number of vertices
        List<List<Integer>> adj = new ArrayList<>();

        // Initialize adjacency list
        for (int i = 0; i < V; i++) adj.add(new ArrayList<>());

        // Example graph:
        // 0 → 1, 1 → 2, 2 → 0 forms a cycle
        adj.get(0).add(1);
        adj.get(1).add(2);
        adj.get(2).add(0);
        adj.get(2).add(3);

        if (isCyclic(V, adj))
            System.out.println("Cycle Detected!");
        else
            System.out.println("No Cycle Found.");
    }
}
