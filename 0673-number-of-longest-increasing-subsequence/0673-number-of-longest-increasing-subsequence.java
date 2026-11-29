class Solution {
    public int findNumberOfLIS(int[] nums) {
        //this is tabulation method solution as memoization is quite tricky here but we should learn that as well ->

        int n = nums.length;
        int dp[] = new int[n];
        int count[] = new int[n];
        

        Arrays.fill(dp, 1);
        Arrays.fill(count, 1);
        int maxLength = 0;
        int ans = 0;

        // start exploring all the options from j....i

        for(int i  = 0 ; i< n ; i++){
            //now explore all options of i
            for(int j = 0 ; j< i ; j++){

                if(nums[j] < nums[i]){
                    if(dp[j]+1 > dp[i]){
                    dp[i] = dp[j]+1;
                    count[i] = count[j];
                }else if(dp[j]+1 == dp[i]){
                        count[i]+=count[j];
                }
                }
                
            }

            maxLength = Math.max(maxLength , dp[i]);
        }


        //now count the number of lis
        for(int i = 0 ; i<n ; i ++){
            if(dp[i] == maxLength){
                ans+=count[i];
            }
        }
        return ans;
    }
}