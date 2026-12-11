class Solution {
    int dp[];
    int n;
    public int maxJumps(int[] arr, int d) {
        // thought process :-> i somehow can realte this to form 2 dp as we only jump to  positions that are lesser than the curretn index for matter if we are moving left right or alternating sequence...
        // i think we can try to put one constraint asked in our problem in our state that is max number of jumps so like dp1[i][2] says the most number of indices you can visit previously from index and also dp2[i][2] says the most number of indices i can visit in forward manner starting from index i upto 2 positions. and i feel we can sum them up at the end and for each value we ll do this and maintian a global maximum which at the end woudl give us a valid answer..
        //so instead of using 2 dp arrays we can simply traverse both the sides for each index and calculate the ans..
        n = arr.length;
        dp = new int[n];
        Arrays.fill(dp, -1);
        int ans = 1;
        for(int i = 0 ; i <n ; i++){
            ans = Math.max(ans , solve(arr , d , i));
        }
        return ans;
    }

    public int solve(int arr[] , int d , int index){

        //base case
        if(dp[index] != -1)return dp[index];

        // now traverse left and right
        int ans =1;

        //traverse right
        for(int j = index+1 ; j<=Math.min(n-1 , index+d) ; j++){
            if(arr[j]>=arr[index]){
                break;
            }
            ans = Math.max(ans , 1+ solve(arr , d , j));
        }

        //traverse left
        for(int j = index-1; j>=Math.max(0,index-d);j--){

            if(arr[j]>=arr[index])break;
            ans = Math.max(ans ,1+ solve(arr,d,j));
        }

        return dp[index]=ans;


    }
}