class Solution {
    public int orangesRotting(int[][] grid) {
        // this is a classic multi source bfs problem..
        // we can also solve this using simple bfs by keeping in mind that we should not infect the neighbour's neighbor in the same loop because time is our constraint over here and infecting them would mess our count up..
        //so instead of the nm^2 approach we can use multisource bfs whcih would give us nm approach itself..
        
        int m = grid.length;
        int n = grid[0].length;
        int fresh = 0;
        Queue<int[]> queue = new LinkedList<>();            
        //first find all the rotten oranges and push them to the queue so that we can start infecting everything simultaneously
        for(int i = 0 ;i <m ; i++){
            for(int j = 0 ; j<n;j++){
                if(grid[i][j] == 2){
                    queue.offer(new int[]{i,j});
                }else if(grid[i][j] == 1)fresh++;
            }
        }

        //now start the main loop
        int dr[] = {-1,1,0,0};
        int dc[] = {0,0,-1,1};
        int time = 0;
        while(!queue.isEmpty() && fresh>0){

            int level = queue.size();
            for(int i = 0; i<level ; i++){

                //pop the node
                int node[] = queue.poll();
                int row = node[0];
                int col = node[1];

                for(int d = 0 ; d<4 ; d++){
                    int nr = row+dr[d];
                    int nc = col+dc[d];

                    if(nr<0 || nc<0 || nr>=m ||nc>=n || grid[nr][nc] != 1)continue;

                    grid[nr][nc] = 2;
                    fresh--;

                    queue.offer(new int[]{nr , nc});
                }
                
            }
            time++;
        }

        return fresh == 0 ? time : -1;

    }
}