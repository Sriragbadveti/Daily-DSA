class Solution {
    public int minimumEffortPath(int[][] heights) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(
        (a, b) -> Integer.compare(a[2], b[2]));

               pq.offer(new int[]{0, 0, 0});

        int dr[] = {-1 , 1 , 0 , 0};
        int dc[]= {0 , 0 , -1 , 1};
         int m = heights.length;
        int n = heights[0].length;

        int dist[][] = new int[m][n];
        for(int di[] : dist){
            Arrays.fill(di , Integer.MAX_VALUE);
        }
        dist[0][0] = 0;

        while(!pq.isEmpty()){
            int currNode[] = pq.poll();
            int row = currNode[0];
            int col = currNode[1];
            int effort = currNode[2];

            if (effort > dist[row][col]) continue;
            if(row== m-1 && col==n-1)return effort;
            //explore the neighbors
            for(int i = 0; i <4 ; i++){
                int nr = row+dr[i];
                int nc = col+dc[i];

                if (nr < 0 || nc < 0 || nr >= m || nc >= n) {
                    continue;
                }

                // Edge weight
                int edgeWeight = Math.abs(
                    heights[row][col] - heights[nr][nc]
                );

                // New effort = maximum edge difference in this path
                int newEffort = Math.max(effort, edgeWeight);

                // Relaxation
                if (newEffort < dist[nr][nc]) {

                    dist[nr][nc] = newEffort;

                    pq.offer(new int[]{nr, nc, newEffort});
                }
            }
        }
        return 0;
    }
}