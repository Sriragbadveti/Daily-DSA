class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        Queue<int[]>queue = new LinkedList<>();
        //check if source and destination are possible i.e both should be 0
        int n = grid.length;

        if (grid[0][0] == 1 || grid[n-1][n-1] == 1) {
    return -1;
}
        int[] dr = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dc = {-1,  0,  1, -1, 1, -1, 0, 1};

        int distance[][] = new int[n][n];
        for(int row[] : distance){
            Arrays.fill(row , -1);
        }

        distance[0][0] = 1;
        queue.offer(new int[]{0, 0});

        while(!queue.isEmpty()){
            int node[] = queue.poll();

            int r = node[0];
            int c = node[1];

            if(r==n-1 && c==n-1)return distance[r][c];

            //explore all directions
            for(int i = 0; i < 8 ; i++){
                int nr = r+dr[i];
                int nc = c+dc[i];

                  if (nr < 0 || nc < 0 || nr >= n || nc >= n) {
                    continue;
                }

                if (grid[nr][nc] == 1 || distance[nr][nc] != -1) {
                    continue;
                }

                distance[nr][nc] = distance[r][c]+1;
                queue.offer(new int[]{nr, nc});
            }


        }

        return -1;
    }
}