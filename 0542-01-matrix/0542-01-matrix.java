class Solution {
    public int[][] updateMatrix(int[][] mat) {
        //this is a classis multi source bfs question..
        //instead of finding the nearest 0 for every 1 .. we do something like form every 0 we find the nearest 1.. it still answers the same question
        int m = mat.length;
        int n = mat[0].length;
        int dist[][] = new int[m][n];
        

        Queue<int[]>queue = new LinkedList<>();

        //now push all the zeroes
        for(int i = 0 ; i<m ; i++){
            for(int j = 0 ;j<n ; j++){
                if(mat[i][j] == 0){
                    queue.offer(new int[]{i,j});
                }else{
                    dist[i][j] = -1;
                }
            }
        }
        int dr [] = {-1,1,0,0};
        int dc [] = {0,0,-1,1};


        while(!queue.isEmpty()){

            int node[] = queue.poll();
            int row = node[0];
            int col = node[1];

            for(int d = 0 ;d<4 ; d++){
                int nr = row+dr[d];
                int nc = col+dc[d];

                if(nr<0 || nc<0 || nr>=m ||nc>=n || dist[nr][nc]!=-1)continue;
                dist[nr][nc] = dist[row][col]+1;
                queue.offer(new int[]{nr , nc});

            }
        }
        return dist;
    }
}