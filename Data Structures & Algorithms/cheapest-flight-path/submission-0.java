class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

        int[] dist = new int[n];

        // Initially, all airports have infinite cost
        Arrays.fill(dist, Integer.MAX_VALUE);

        // Cost to reach source is 0
        dist[src] = 0;

        // Maximum flights allowed = k + 1
        for (int i = 0; i <= k; i++) {

            // Copy previous distances
            int[] temp = dist.clone();

            // Relax every flight
            for (int[] flight : flights) {

                int u = flight[0];
                int v = flight[1];
                int price = flight[2];

                // Check if source airport is reachable
                if (dist[u] != Integer.MAX_VALUE) {

                    temp[v] = Math.min(
                        temp[v],
                        dist[u] + price
                    );
                }
            }

            // Update distances after this round
            dist = temp;
        }

        // Check if destination is reachable
        if (dist[dst] == Integer.MAX_VALUE) {
            return -1;
        }

        return dist[dst];
    }
}
