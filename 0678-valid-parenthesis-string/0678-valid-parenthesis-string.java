class Solution {
    int dp[][];
    int n ;
    public boolean checkValidString(String s) {
         n = s.length();
            dp = new int[n][n];
         for (int[] row : dp) {
            Arrays.fill(row, -1);
        }


        return solve(s , 0 , 0) == 1;
    }

    public int solve(String s , int index , int balance) {

        //base case

        if(balance<0)return 0;
        if(index == n ){
            return balance == 0 ? 1 : 0;
        }

        if(dp[index][balance] != -1)return dp[index][balance];
        int ans = 0;

        if(s.charAt(index) == '('){
            ans = solve(s , index+1 , balance+1);
        }else if(s.charAt(index) == ')'){
            ans = solve(s, index+1 , balance-1);
        }else{

            ans = solve(s , index+1 , balance+1);
            ans = Math.max(ans , solve(s,index+1 , balance-1));
            ans = Math.max(ans , solve(s , index+1 , balance));
        }

        return dp[index][balance] = ans;
    }
}