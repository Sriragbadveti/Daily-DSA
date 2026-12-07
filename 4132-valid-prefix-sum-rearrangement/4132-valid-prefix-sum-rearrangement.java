class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        
        long prefix = 0;
        int n = nums.length;
        for(int i = 0 ; i<n ; i++){
            prefix = prefix+nums[i];
        }

        if(prefix == k) return new int[]{};

        prefix = 0;

        Arrays.sort(nums);
        for(int i = 0 ; i< n ; i ++){
            prefix+=nums[i];

            if(prefix==k){
                if(nums[n-1]!=nums[i]){
                    swap(nums , i , n-1);
                }else if(nums[0] != nums[i]){
                    swap(nums , 0 , n-1);
                }else return new int[]{};;
            }
        }     
        return nums;
    }
    private void swap(int[] nums, int x, int y) {
        int temp = nums[x];
        nums[x] = nums[y];
        nums[y] = temp;
    }
}