class Solution {

    int[][] dp;

    public boolean stoneGame(int[] piles) {
        int n = piles.length;
        dp = new int[n][n];

        for (int[] row : dp) {
            Arrays.fill(row, Integer.MIN_VALUE);
        }

        return solve(0, n - 1, piles) > 0;
    }

    public int solve(int i, int j, int[] piles) {

        if (i == j) {
            return piles[i];
        }

        if (dp[i][j] != Integer.MIN_VALUE) {
            return dp[i][j];
        }

        int left = piles[i] - solve(i + 1, j, piles);
        int right = piles[j] - solve(i, j - 1, piles);

        return dp[i][j] = Math.max(left, right);
    }
}