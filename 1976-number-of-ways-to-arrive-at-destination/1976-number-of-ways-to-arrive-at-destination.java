
class Solution {
    public int countPaths(int n, int[][] roads) {
        int MOD = 1_000_000_007;

        // Build adjacency list
        List<int[]> adj[] = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }

        for (int road[] : roads) {
            int u = road[0];
            int v = road[1];
            int w = road[2];

            adj[u].add(new int[]{v, w});
            adj[v].add(new int[]{u, w});
        }

        // Distance and number of shortest paths
        long dist[] = new long[n];
        int ways[] = new int[n];

        Arrays.fill(dist, Long.MAX_VALUE);

        dist[0] = 0;
        ways[0] = 1;

        // Min heap: {distance, node}
        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a[0], b[0])
        );

        pq.offer(new long[]{0L, 0});

        while (!pq.isEmpty()) {
            long curr[] = pq.poll();

            long d = curr[0];
            int u = (int) curr[1];

            // Skip outdated entries
            if (d > dist[u]) continue;

            for (int edge[] : adj[u]) {
                int v = edge[0];
                int w = edge[1];

                long newDist = d + w;

                // Case 1: Found a shorter path
                if (newDist < dist[v]) {
                    dist[v] = newDist;
                    ways[v] = ways[u];

                    pq.offer(new long[]{newDist, v});
                }

                // Case 2: Found another equally short path
                else if (newDist == dist[v]) {
                    ways[v] = (ways[v] + ways[u]) % MOD;
                }
            }
        }

        return ways[n - 1];
    }
}
