
import java.util.*;

class Solution {
    public double maxProbability(int n, int[][] edges, double[] succProb,
                                int start_node, int end_node) {

        // Build adjacency list
        List<double[]>[] adj = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }

        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            double prob = succProb[i];

            adj[u].add(new double[]{v, prob});
            adj[v].add(new double[]{u, prob});
        }

        // Maximum probability to reach each node
        double[] dist = new double[n];
        dist[start_node] = 1.0;

        // Max heap: {probability, node}
        PriorityQueue<double[]> pq = new PriorityQueue<>(
            (a, b) -> Double.compare(b[0], a[0])
        );

        pq.offer(new double[]{1.0, start_node});

        while (!pq.isEmpty()) {

            double[] curr = pq.poll();

            double prob = curr[0];
            int u = (int) curr[1];

            // Skip outdated entries
            if (prob < dist[u]) continue;

            // Destination reached
            if (u == end_node) return prob;

            for (double[] edge : adj[u]) {

                int v = (int) edge[0];
                double edgeProb = edge[1];

                double newProb = prob * edgeProb;

                if (newProb > dist[v]) {

                    dist[v] = newProb;

                    pq.offer(new double[]{newProb, v});
                }
            }
        }

        return 0.0;
    }
}
