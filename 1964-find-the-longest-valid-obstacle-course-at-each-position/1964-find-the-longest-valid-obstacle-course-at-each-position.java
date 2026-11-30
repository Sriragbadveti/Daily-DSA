class Solution {

    public int[] longestObstacleCourseAtEachPosition(int[] obstacles) {

        int n = obstacles.length;

        int[] tails = new int[n];
        int[] ans = new int[n];

        int size = 0;

        for (int i = 0; i < n; i++) {

            int curr = obstacles[i];

            // Find first element strictly greater than curr
            int l = 0;
            int r = size;

            while (l < r) {

                int mid = l + (r - l) / 2;

                if (tails[mid] <= curr) {
                    l = mid + 1;
                } else {
                    r = mid;
                }
            }

            // Position where curr should be placed
            tails[l] = curr;

            if (l == size) {
                size++;
            }

            ans[i] = l + 1;
        }

        return ans;
    }
}