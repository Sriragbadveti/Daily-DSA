class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        // we will solve this question using dijkstra's algorithm

        //lets make a directed adjacency list

        List<List<int[]>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : times) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            adj.get(u).add(new int[] { v, w });
        }

        //now make the dustance array
        int[] dist = new int[n + 1];

        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[k] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(a[1], b[1]));

        pq.offer(new int[] { k, 0 });
        while (!pq.isEmpty()) {

            int currNode[] = pq.poll();
            int node = currNode[0];
            int d = currNode[1];

            if (d > dist[node])
                continue;

            //now explore all the neighbors
            for (int neighbor[] : adj.get(node)) {
                int nextNode = neighbor[0];
                int nextWeight = neighbor[1];

                //now the relaxation logic
                if (d + nextWeight < dist[nextNode]) {
                    dist[nextNode] = d + nextWeight;
                    pq.offer(new int[] { nextNode, dist[nextNode] });
                }
            }
        }

        int ans = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE)
                return -1;
            ans = Math.max(ans, dist[i]);
        }
        return ans;
    }
}