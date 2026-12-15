
import java.util.*;

class Solution {
    public int minCost(int maxTime, int[][] edges, int[] passingFees) {

        int n = passingFees.length;

        // dist[node][time] = minimum cost to reach node at exactly time
        int[][] dist = new int[n][maxTime + 1];

        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        // Build adjacency list: {neighbour, travelTime}
        List<int[]>[] adj = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int t = edge[2];

            adj[u].add(new int[]{v, t});
            adj[v].add(new int[]{u, t});
        }

        // Min heap: {cost, time, node}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        dist[0][0] = passingFees[0];

        pq.offer(new int[]{passingFees[0], 0, 0});

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int cost = curr[0];
            int time = curr[1];
            int u = curr[2];

            // Skip outdated states
            if (cost > dist[u][time]) continue;

            // Destination reached with minimum cost
            if (u == n - 1) return cost;

            for (int[] edge : adj[u]) {

                int v = edge[0];
                int travelTime = edge[1];

                int newTime = time + travelTime;

                // Time constraint
                if (newTime > maxTime) continue;

                int newCost = cost + passingFees[v];

                // Relaxation
                if (newCost < dist[v][newTime]) {

                    dist[v][newTime] = newCost;

                    pq.offer(new int[]{newCost, newTime, v});
                }
            }
        }

        return -1;
    }
}
