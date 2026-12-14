
class Solution {

    int[][] dp;
    int n, m;

    public int countPyramids(int[][] grid) {

        m = grid.length;
        n = grid[0].length;

        dp = new int[m][n];

        int result = solve(grid);

        // Flip vertically
        for (int i = 0; i < m / 2; i++) {
            int[] temp = grid[i];
            grid[i] = grid[m - 1 - i];
            grid[m - 1 - i] = temp;
        }

        // Fresh DP for inverted pyramids
        dp = new int[m][n];

        result += solve(grid);

        return result;
    }

    public int solve(int[][] grid) {

        int result = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0) continue;

                dp[i][j] = 1;

                if (i > 0 && j > 0 && j < n - 1) {

                    dp[i][j] = 1 + Math.min(
                        dp[i - 1][j],
                        Math.min(dp[i - 1][j - 1],
                                 dp[i - 1][j + 1])
                    );

                }

                result += dp[i][j] - 1;
            }
        }

        return result;
    }
}
