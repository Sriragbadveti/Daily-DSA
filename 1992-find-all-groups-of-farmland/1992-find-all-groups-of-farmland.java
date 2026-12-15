class Solution {
    int m;
    int n ;
    public int[][] findFarmland(int[][] land) {
        m = land.length;
        n = land[0].length; 
        List<int[]> result = new ArrayList<>();
        
        for(int i = 0; i<m ; i++){
            for(int j = 0 ; j<n ;j++){
                if(land[i][j] == 0)continue;
                //check if the current 1 has a 1 above it or beside it to the left
                if (i > 0 && land[i - 1][j] == 1) continue;
                if (j > 0 && land[i][j - 1] == 1) continue;
                //if its still a valid top left then send it to get the bottom right coordinates
                int[] bottomRight = getCord(land , i , j);
                result.add(new int[]{
                    i, j,
                    bottomRight[0], bottomRight[1]
                });

            }
        }
        return result.toArray(new int[result.size()][]);
    }

    public int[] getCord(int land[][] , int i , int j){
        
        int ans[] = new int[2];

        int col = j;
        int row = i;
        while(col<n && land[i][col] == 1){
            col++;
        }

        ans[1] = col-1;

        while(row<m && land[row][j] == 1){
            row++;
        }

        ans[0] = row-1;

        return ans; 
    }
}