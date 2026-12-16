class Solution {
    public int longestSubarray(int[] nums) {
        //for these type of questions where we deal with at most 1 deletion or delete only 1 and take max subarray always think of playing aroun dwith pref and suff arrrays always think about replacing the currr element and joining 2 ends we ll do the same in this questions also...

        int n = nums.length;
        int pref[] = new int[n];
        int suff[] = new int[n];

        //build the pref array
         pref[0] = 1;
        for(int i=1;i<n;i++){
            if(nums[i-1] <= nums[i]) pref[i] = pref[i-1] + 1;
            else pref[i] = 1;
        }

        suff[n-1] = 1;
        for(int i=n-2;i>=0;i--){
            if(nums[i] <= nums[i+1]) suff[i] = suff[i+1] + 1;
            else suff[i] = 1;
        }

        //build the array without any repalcement just in case if thats valid
        int res = 0;
        for(int i=0;i<n;i++){
            if(pref[i] >= res) res = pref[i] + 1;
        }

        //now do the main loop
        
        for(int i = 1 ; i< n-1 ; i++){
            if(nums[i-1] <= nums[i+1]){
                res = Math.max(res , pref[i-1] + 1 + suff[i+1]);
            }
        }

        return res>n ? n:res;

    }
}