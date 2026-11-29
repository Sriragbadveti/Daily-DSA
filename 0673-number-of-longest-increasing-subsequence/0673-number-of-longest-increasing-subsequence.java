class Solution {
    int dp[];
    int count[];
    public int findNumberOfLIS(int[] nums) {
        // this is the memoized verison of it for our better understanding
        int n = nums.length;
        dp = new int[n];
        count = new int[n];
        Arrays.fill(dp , -1);

        int maxLength = 0;
        int ans = 0;

        //now for every index i explore al the previous indexes of it i.e j
        for(int i = 0 ; i<n ; i++){
            maxLength = Math.max(maxLength , solve(nums , i));
        }

        // Count all LIS having the global maximum length
        for (int i = 0; i < n; i++) {
            if (dp[i] == maxLength) {
                ans += count[i];
            }
        }

        return ans;
        
    }

    public int solve(int nums [] , int i){
        //base case
        if(dp[i]!=-1)return dp[i];

        //set dp and counbt to 1 becasue they are defualt values , any element has a subsequence of 1 by default
        dp[i] = 1;
        count[i] = 1;

        //now explore all the options from the previous indexes to the current given index
        for(int j= 0 ; j<i ; j++){

            if(nums[j] < nums[i]){
                int extend = 1+solve(nums , j);

                if(extend > dp[i]){
                    dp[i] = extend;
                    count[i] = count[j];
                }else if(extend == dp[i]){
                    count[i]+=count[j];
                }
            }
        }
        return dp[i];
    }
}