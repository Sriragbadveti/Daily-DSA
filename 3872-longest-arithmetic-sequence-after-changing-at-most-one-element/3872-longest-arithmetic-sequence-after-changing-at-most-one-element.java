class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        // L[i]: longest arithmetic subarray ENDING at i
        // R[i]: longest arithmetic subarray STARTING at i
        int[] L = new int[n], R = new int[n];
        L[0] = 1; L[1] = 2;
        for (int i = 2; i < n; i++)
            L[i] = (nums[i] - nums[i-1] == nums[i-1] - nums[i-2]) ? L[i-1] + 1 : 2;

        R[n-1] = 1; R[n-2] = 2;
        for (int i = n - 3; i >= 0; i--)
            R[i] = (nums[i+1] - nums[i] == nums[i+2] - nums[i+1]) ? R[i+1] + 1 : 2;

        int ans = 0;
        for (int i = 0; i < n; i++) ans = Math.max(ans, L[i]);   // no change needed

        for (int i = 0; i < n; i++) {                            // try changing nums[i]
            if (i > 0)     ans = Math.max(ans, L[i-1] + 1);      // extend left run
            if (i < n - 1) ans = Math.max(ans, R[i+1] + 1);      // extend right run

            if (i > 0 && i < n - 1) {                            // bridge both sides
                int gap = nums[i+1] - nums[i-1];
                if (gap % 2 == 0) {
                    int d = gap / 2;
                    int left  = (i >= 2    && nums[i-1] - nums[i-2] == d) ? L[i-1] : 1;
                    int right = (i + 2 < n && nums[i+2] - nums[i+1] == d) ? R[i+1] : 1;
                    ans = Math.max(ans, left + 1 + right);
                }
            }
        }
        return Math.min(ans, n);
    }
}