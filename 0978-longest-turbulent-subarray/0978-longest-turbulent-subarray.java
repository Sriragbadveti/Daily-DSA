class Solution {
    int dp[][];
    int n;
    public int maxTurbulenceSize(int[] arr) {
       //thought process:-> trying to include the constraint asked in the dp state...
       // so somewhat thinking like dp[i][bool yes] which says the longest subarrat ending at index i which is turbulent which has the previous value trend up or down which is stored in the boolean constraint on the dp state
       //so for every index i we ll start checking from j and i dont think so that will work i think just checking index-1 would give us the answer for it if we are at indedx 4 with value of lets say 5 and roev value is 4 .. we ll check based on our bool state if its yes that means the next index should be greater if no the next index should be a smaller element if its yes then we ll see if(index-1 < index) if yes then dp[i-1][bool]+1 else dp[i][bool] = 1

        n = arr.length;
        dp = new int[n][2];
        for(int row[] : dp){
            Arrays.fill(row,-1);
        }
        int ans = 1;
        for(int i = 0 ; i<n ; i++){
            ans = Math.max(ans , solve(i , arr , 0));
            ans = Math.max(ans , solve(i , arr , 1));
        }
        return ans;
    }
    
    public int solve(int index , int arr[] , int direction ){
        //base case
        if(index==0){
           return dp[index][direction] = 1;
        }

        //check memo table
        if(dp[index][direction]!=-1)return dp[index][direction];

        //main checks
        if(direction == 1){
            if(arr[index-1] < arr[index]){
                return dp[index][direction] = solve(index-1 , arr , 0)+1;
            }
        }else{
            if(arr[index-1]>arr[index]){
               return  dp[index][direction] = solve(index-1 , arr , 1)+1;
            }
        }

        return dp[index][direction] = 1;

    }
}