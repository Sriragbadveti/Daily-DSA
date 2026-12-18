class Solution {
    long dp[];
    long pref[];
    long cpref[];
    int n;
    int k;

    public long minimumCost(int[] nums, int[] cost, int k) {
        n = nums.length;
        this.k = k;
        dp = new long[n];
        Arrays.fill(dp, -1);

        pref = new long[n];
        cpref = new long[n];
        for (int i = 0; i < n; i++) {
            pref[i]  = (i > 0 ? pref[i - 1]  : 0) + nums[i];
            cpref[i] = (i > 0 ? cpref[i - 1] : 0) + cost[i];
        }
        return solve(0);
    }

    // min cost to split nums[l..n-1] when a new piece starts at l
    public long solve(int l) {
        if (l == n) return 0;
        if (dp[l] != -1) return dp[l];

        long before = (l > 0 ? cpref[l - 1] : 0);
        long startCharge = (long) k * (cpref[n - 1] - before);   // k * sum(cost[l..n-1])

        long best = Long.MAX_VALUE;
        for (int r = l; r < n; r++) {
            long b = cpref[r] - before;                          // sum(cost[l..r])
            best = Math.min(best, pref[r] * b + startCharge + solve(r + 1));
        }
        return dp[l] = best;
    }
}