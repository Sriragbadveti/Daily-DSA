class Solution {
    public long subArrayRanges(int[] nums) {
        //we can also do this in n^2 approach.. but a stack approach is better and efficient
        //for each element calculate for how many elements is it gonna remain min/min to the left and also to the right
        //in the end combine them and multiply them to get a perf sol

        int n = nums.length;
        long minleft[] = new long[n];
        long minright[] = new long[n];
        long maxleft[] = new long[n];
        long maxright[] = new long[n];
        Stack<int[]>stack = new Stack<>();

        //now start filling every array
        for(int i = 0 ; i<n ; i++){
            int count = 1;
            while(!stack.isEmpty() && stack.peek()[0] > nums[i]){
                count+=stack.pop()[1];
            }
            minleft[i] = count;
            stack.push(new int[]{nums[i] , count});
        }

        stack.clear();

        for(int i = n-1 ; i>=0 ; i--){
            int count = 1;
            while(!stack.isEmpty() && stack.peek()[0] >= nums[i] ){
                count+=stack.pop()[1];
            }

            minright[i] = count;
            stack.push(new int[] { nums[i] , count});
        }
        stack.clear();

        for(int i = 0 ; i<n ; i++){
            int count = 1;
            while(!stack.isEmpty() && stack.peek()[0] < nums[i]){
                count+=stack.pop()[1];
            }
            maxleft[i] = count;
            stack.push(new int[]{nums[i] , count});
        }
        stack.clear();

        for(int i = n-1 ; i>=0 ; i--){
            int count = 1;
            while(!stack.isEmpty() && stack.peek()[0] <= nums[i] ){
                count+=stack.pop()[1];
            }

            maxright[i] = count;
            stack.push(new int[] { nums[i] , count});
        }
        stack.clear();

        long totalMin = 0;
        long totalMax = 0;

        for (int i = 0; i < n; i++) {
            totalMin += (long) nums[i] * minleft[i] * minright[i];
            totalMax += (long) nums[i] * maxleft[i] * maxright[i];
        }

        return totalMax - totalMin;


    }
}