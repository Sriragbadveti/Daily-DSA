
class Solution {
    public long maxProduct(int[] nums) {
         
        
        int n = nums.length;
        long LIM = 100000L;
        Arrays.sort(nums); 


        //we took 3 max elements because what if the original array itself is the max product but officially we just have to find max1*max2*replacement(smallest num)

        long max1 = nums[n-1];
        long max2 = nums[n-2];
        long max3 = nums[n-3];

        long min1 = nums[0];
        long min2 = nums[1];

        long base1 = max1*max2*max3;
        long base2 = max1*min1*min2;
        long baseLine = Math.max(base1 , base2);

        long cand1 = max1*max2*LIM;
        long cand2 = min1*min2*LIM;
        long cand3 = -LIM * max1 * max2;
        long cand4 = -LIM * min1 * min2;

        long cand5 = -LIM * max1 * min1;

        return Math.max(
                baseLine,
                Math.max(
                    Math.max(cand1, cand2),
                    Math.max(Math.max(cand3, cand4), cand5)
                )
        );


        
        
    }
}