class Solution {
    public boolean validTree(int n, int[][] edges) {

        // A tree must have exactly n-1 edges
        if (edges.length != n - 1) {
            return false;
        }

        // Create adjacency list
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] visited = new boolean[n];

        // Check for cycle
        if (bfs(0, adj, visited)) {
            return false;
        }

        // Check connectivity
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                return false;
            }
        }

        return true;
    }

    public boolean bfs(int start,
                       ArrayList<ArrayList<Integer>> adj,
                       boolean[] visited) {

        Queue<int[]> q = new LinkedList<>();

        q.offer(new int[]{start, -1});
        visited[start] = true;

        while (!q.isEmpty()) {

            int[] curr = q.poll();

            int node = curr[0];
            int parent = curr[1];

            for (int neighbor : adj.get(node)) {

                if (!visited[neighbor]) {

                    visited[neighbor] = true;
                    q.offer(new int[]{neighbor, node});

                } else if (neighbor != parent) {

                    return true;
                }
            }
        }

        return false;
    }
}