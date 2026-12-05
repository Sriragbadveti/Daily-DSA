class Solution {
    int dp[][];
    int n ;
    public int minCost(int n, int[] cuts) {
        int m = cuts.length;

        int[] arr = new int[m + 2];
        arr[0] = 0;
        arr[m + 1] = n;

        for (int i = 0; i < m; i++) {
            arr[i + 1] = cuts[i];
        }

        Arrays.sort(arr);

        dp = new int[m + 2][m + 2];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solve(arr, 0, m + 1);

       
    }
    public int solve(int arr[] , int l , int r){
        //base case

        if(l+1 == r) return 0;

        if(dp[l][r] != -1) return dp[l][r];

        //now try every possible cut and take the minimum
        int ans = Integer.MAX_VALUE;
        for(int k = l+1 ; k<r ; k++){
            int cost = (arr[r] - arr[l]) + solve(arr , l , k) + solve(arr, k , r);
            ans  = Math.min(ans , cost);
        }

        return dp[l][r] = ans;

    }
}