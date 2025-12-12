public class 09BipartiteCheckusingBFS {
 public boolean check(int start, int[][] graph, int[] color) {
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        color[start] = 0; // Start with color 0

        while (!q.isEmpty()) {
            int node = q.poll();

            for (int neighbor : graph[node]) {
                if (color[neighbor] == -1) { // If the neighbor is not colored
                    color[neighbor] = 1 - color[node]; // Assign opposite color
                    q.add(neighbor);
                } else if (color[neighbor] == color[node]) {
                    return false; // If the neighbor has the same color, not bipartite
                }
            }
        }
        return true;
    }

    public boolean isBipartite(int[][] graph) {
        int v = graph.length; // Number of vertices
        int[] color = new int[v];
        Arrays.fill(color, -1); // Initialize all nodes as uncolored (-1)

        for (int i = 0; i < v; i++) {
            if (color[i] == -1) { // Start BFS only for unvisited nodes
                if (!check(i, graph, color)) {
                    return false;
                }
            }
        }
        return true;
    }
}