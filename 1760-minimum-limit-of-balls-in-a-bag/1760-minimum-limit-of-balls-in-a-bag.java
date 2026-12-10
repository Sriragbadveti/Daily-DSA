class Solution {
    public int minimumSize(int[] nums, int maxOperations) {
        // now we will implement bsoa technique
        //the low is going to be 1 
        //the high is going to be max value in the array

        int low = 1;
        int high = 0 ;
        int n = nums.length;
        for(int i  = 0 ; i<n ; i++){
            high = Math.max(high , nums[i]);
        }

        //now implement the classic binary search
        int ans  = -1;
        while(low<=high){
            int mid = (low+high)/2;

            if(check(mid ,  n , nums , maxOperations) == 1){
                high = mid-1;
                ans = mid;
            }else{
                low = mid+1;
            }
        }

        return ans;

    }

    public int check(int mid , int n , int nums[] , int maxOperations){
        //now write the check function for this
        //this comes under atomic item contribution form of check bsoa

        long ans = 0;
        for(int i =  0 ; i<n ; i++){
            ans+=(nums[i]-1)/mid;
        }
        if(ans<=maxOperations){
            return 1;
        }else{
            return 0;
        }
    }
}