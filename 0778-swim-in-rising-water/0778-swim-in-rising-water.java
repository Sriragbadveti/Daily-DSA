class Solution {
    public int swimInWater(int[][] grid) {
        //after a lot of pondering around with the idea of maitnain the dist array with minimizng time in it we got it all wrong
        // always rememeber while using the dist array ask yourself what am i minimzing or maximizing along the path ways.. in this question it is water level which infact is time...
        //so basically to reach a particular cell if you have the elevation already then the time taken to move to that cell is the curr value of the grid[i][j] only but if you dont have that instead of simulating the watiing process just take the next cell values and put it in this array because time and waterlebel are not 2 diff things here if you have 5 and neigbour cell is 9 you have to wait until the time is 9 so instead take 9 and put it in the dist array so simultaneously we are doing th esame thing..
        // in the end anyways we have to return the time so remember time == water level so basically dist[n-1][n-1] -> itself is our answer..

        int n = grid[0].length;
        int dist[][] = new int[n][n];
        for (int row[] : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        dist[0][0] = grid[0][0];
        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(a[0], b[0]));

        pq.offer(new int[] { grid[0][0], 0, 0 });

        //the directions to move
        int[][] dirs = {
                { 0, 1 },
                { 0, -1 },
                { 1, 0 },
                { -1, 0 }
        };

        //now start the main looping
        while (!pq.isEmpty()) {

            int node[] = pq.poll();
            int time = node[0];
            int row = node[1];
            int col = node[2];

            //remove the outdated and entried
            if(time>dist[row][col])continue;
            
            //if we reached the end then just return
           if(row==n-1 && col==n-1)return time;

            for(int d[] : dirs){
                int nr = row+d[0];
                int nc = col+d[1];

                if (nr < 0 || nc < 0 || nr >= n || nc >= n) {
                    continue;
                }

                int newTime = Math.max(time , grid[nr][nc]);
                if(newTime < dist[nr][nc]){
                    dist[nr][nc] = newTime;
                    pq.offer(new int[]{newTime, nr, nc});
                }
            } 

        }

        return -1;

    }
}