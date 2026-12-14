class Solution {
    public int shortestSubarray(int[] nums, int k) {
        
        //we gotta maintain a monotonic deque for this problem so that we can eliminate the candidates we dont need
        int n = nums.length;
        Deque<Integer> deq = new ArrayDeque<>();
        long pref[] = new long[n+1];
        
        for(int i = 0 ; i<n ; i++){
            pref[i+1] = pref[i] + nums[i]; 
        }

        //now start the main loop and check  the conditions and update the candidates
        int ans = Integer.MAX_VALUE;
        deq.offerLast(0);
        for(int j = 0 ; j <=n; j++){

            //if we found a valid candidate
            while(!deq.isEmpty() && pref[j] - pref[deq.peekFirst()] >= k){
                ans = Math.min(ans , j-deq.pollFirst());
            }

            //if we didnt find a candidate but our curr j is lesser and better than last elements in the deq
            while(!deq.isEmpty() && pref[j] <= pref[deq.peekLast()]){
                deq.pollLast();
            }

            deq.offerLast(j);
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}