class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        //this isnt a traditional kahn's algo question simply we just have to traverse queries and check if everything is true or not so instead of recalculating ans for every query we can use dp and save if node i->j is reachable or not using a boolean 2d dp array if i->j is reacahble then j->k is also reachable
        boolean dp [][] = new boolean[numCourses][numCourses];
        //mark the pre requisites


        for(int adj[] : prerequisites ){
            int u = adj[0];
            int v = adj[1];
            dp[u][v] = true;
        }

        //now do the pre-processing
        // we are triple loopin gbecause every are treating every node as the intermediate node and then checking for it...i.e i-> source node , j-> destination node , k-> intermediate node
        for(int k = 0 ; k<numCourses ; k++){
            for(int i = 0 ; i<numCourses; i++){
                for(int j = 0 ; j<numCourses ; j++){

                    //now check the reachability condition
                    if(dp[i][k] && dp[k][j]){
                        dp[i][j] = true;
                    }
                }
            }
        }

        //now traverse the queries and compute the final boolean ans array
        List<Boolean>ans = new ArrayList<>();

        for(int query[] : queries){
            int u = query[0];
            int v = query[1];
            ans.add(dp[u][v]);
        }

        return ans;
    }
}