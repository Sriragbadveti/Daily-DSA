class Solution {
    public int minimumAverageDifference(int[] nums) {
        //solve using prefix sums
        int n = nums.length;
        long prefix[] = new long[n];
        long totalSum = 0;

        //make the prefix array
        for (int i = 0; i < n; i++) {
           prefix[i] = (i == 0) ? nums[i] : prefix[i - 1] + nums[i];
            totalSum += nums[i];
        }

        //now calculate the main answer in the loop
        long minDiff = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            long prefixSum = prefix[i] / (i + 1);
            long suffixSum = (i == n - 1)
                    ? 0
                    : (totalSum - prefix[i]) / (n - i - 1);

            long currAns = Math.abs(prefixSum - suffixSum);
            
            if (currAns < minDiff) {
                minDiff = (int) currAns;
                ans = i;
            }
        }
        return ans;
    }
}