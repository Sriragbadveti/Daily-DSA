import java.util.*;

class Solution {

    public int maxEnvelopes(int[][] envelopes) {

        int n = envelopes.length;

        // Sort width ascending, height descending
        Arrays.sort(envelopes, (a, b) -> {
            if (a[0] == b[0]) {
                return Integer.compare(b[1], a[1]);
            }
            return Integer.compare(a[0], b[0]);
        });

        int[] tails = new int[n];
        int size = 0;

        for (int i = 0; i < n; i++) {

            int height = envelopes[i][1];

            int l = 0;
            int r = size;

            // Find first element >= height
            while (l < r) {

                int mid = l + (r - l) / 2;

                if (tails[mid] < height) {
                    l = mid + 1;
                } else {
                    r = mid;
                }
            }

            tails[l] = height;

            if (l == size) {
                size++;
            }
        }

        return size;
    }
}