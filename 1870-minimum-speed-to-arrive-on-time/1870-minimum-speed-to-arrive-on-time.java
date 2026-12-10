class Solution {
    int n;

    public int minSpeedOnTime(int[] dist, double hour) {
        //here is the binary search on answer solution for this
        // the low for this problem  can be like 1 becayse the minimim speed is 1
        // the high for this problem as said in the question is 1e7.. 
        // so out bsoa will be between 1 and 1e7.. since this is atomic item contribution problem for the check function so we have to design it accordingly

        int low = 1;
        int high = (int) 1e7; // 10000000
        int ans = -1;
        n = dist.length;

        //start the binary search
        while (low <= high) {
            int mid = (low + high) / 2;

            if (check(mid,dist,hour) == 1) {
                high = mid-1;
                ans = mid;
            } else {
                low = mid + 1;
            }
        }
        return ans;

    }

    public int check(int mid , int dist[] , double hour) {
        double ans = 0;

        for (int i = 0; i < n; i++) {
            if (i == n - 1) {
                ans += (double) dist[i] / mid;
            } else {
                ans += Math.ceil((double) dist[i] / mid);
            }

        }

        if (ans <= hour)
            return 1;
        return 0;
    }
}