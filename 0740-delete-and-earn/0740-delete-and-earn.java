class Solution {
    int dp [];
    public int deleteAndEarn(int[] nums) {
        int n  = nums.length;
        dp = new int[n];
        Arrays.fill(dp , -1);

        List<Integer> values = new ArrayList<>();
        List<Integer> points = new ArrayList<>();
        Arrays.sort(nums);

        for(int num : nums){
            if(values.size()!=0 && values.get(values.size()-1) == num){
                int last = points.size()-1;
                points.set(last, points.get(last) + num);
            }else{
                points.add(num);
                values.add(num);
            }
        }

        return solve(values , points  , 0);
    }

    public int solve(List<Integer>values , List<Integer>points , int index){

        //base case
        if(index >= values.size())return 0;

        if(dp[index] != -1) return dp[index];
        
        //take condition
        int next = index+1;
        if(next<values.size() && values.get(next) == values.get(index)+1){
            next++;
        }

        int take = points.get(index)+solve(values , points , next);


        //skip condition
        int skip = solve(values , points , index+1);

        return dp[index] = Math.max(take , skip);
    }
}