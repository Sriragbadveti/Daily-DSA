class Solution {
    int[] dp;

    public int maximumCostSubstring(String s, String chars, int[] vals) {
        int n = s.length();
        dp = new int[n];
        Arrays.fill(dp, Integer.MIN_VALUE);

        int[] value = new int[26];

        // Default alphabet values
        for (int i = 0; i < 26; i++) {
            value[i] = i + 1;
        }

        // Override values for characters in chars
        for (int i = 0; i < chars.length(); i++) {
            value[chars.charAt(i) - 'a'] = vals[i];
        }

        int ans = 0;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, solve(i, s, value));
        }

        return ans;
    }

    public int solve(int index, String s, int[] value) {
        if (index == 0) {
            return dp[index] = value[s.charAt(index) - 'a'];
        }

        if (dp[index] != Integer.MIN_VALUE) {
            return dp[index];
        }

        int currentValue = value[s.charAt(index) - 'a'];

        return dp[index] = Math.max(
            solve(index - 1, s, value) + currentValue,
            currentValue
        );
    }
}