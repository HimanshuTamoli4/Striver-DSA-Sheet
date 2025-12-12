public class 12Dijkistra_Algo {
     // Method to find the shortest path using Dijkstra's algorithm
    public List<Integer> shortestPath(int n, int m, int[][] edges) {

        // Create an adjacency list to store the graph as {node1 -> {node2, edge weight}}
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        
        // Build the adjacency list from the edge list
        for (int[] edge : edges) {
            adj.get(edge[0]).add(new int[]{edge[1], edge[2]});
            adj.get(edge[1]).add(new int[]{edge[0], edge[2]});
        }

        // Priority queue to store {distance, node} and extract the node with the minimum distance
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));

        // Distance array to store shortest distances and parent array to track the path
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        int[] parent = new int[n + 1];
        for (int i = 1; i <= n; i++) parent[i] = i;

        dist[1] = 0;  // Set the distance of the source node to 0
        pq.add(new int[]{0, 1});  // Push the source node into the queue

        while (!pq.isEmpty()) {
            int[] top = pq.poll();
            int node = top[1];
            int dis = top[0];

            // Iterate through the adjacent nodes of the current node
            for (int[] neighbor : adj.get(node)) {
                int adjNode = neighbor[0];
                int edW = neighbor[1];

                // If the new computed distance is smaller, update the distance and parent
                if (dis + edW < dist[adjNode]) {
                    dist[adjNode] = dis + edW;
                    pq.add(new int[]{dis + edW, adjNode});
                    parent[adjNode] = node;
                }
            }
        }

        // If there's no path to the destination node, return an empty list with -1
        if (dist[n] == Integer.MAX_VALUE) return Collections.singletonList(-1);

        // Store the final path by backtracking from the destination node
        List<Integer> path = new ArrayList<>();
        int node = n;
        while (parent[node] != node) {
            path.add(node);
            node = parent[node];
        }
        path.add(1);  // Add the source node to the path

        // Reverse the path to get the correct order from source to destination
        Collections.reverse(path);
        return path;
    }
}

public class Main {

    public static void main(String[] args) {

        // Input data
        int n = 5, m = 6;
        int[][] edges = {{1, 2, 2}, {2, 5, 5}, {2, 3, 4}, {1, 4, 1}, {4, 3, 3}, {3, 5, 1}};

        // Create an object of the Solution class
        Solution obj = new Solution();

        // Find the shortest path
        List<Integer> path = obj.shortestPath(n, m, edges);

        // Output the path
        for (int city : path) {
            System.out.print(city + " ");
        }
        System.out.println();
    }
}