
class Solution {
    public int maxDistance(int[][] grid) {
        int n = grid.length;

        Queue<int[]> q = new ArrayDeque<>();

        int land = 0;
        int water = 0;

        // Push all land cells into the queue
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    q.offer(new int[]{i, j});
                    land++;
                } else {
                    water++;
                }
            }
        }

        // All land or all water
        if (land == 0 || water == 0) return -1;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        int distance = -1;

        while (!q.isEmpty()) {
            int size = q.size();
            distance++;

            for (int i = 0; i < size; i++) {
                int[] curr = q.poll();

                int r = curr[0];
                int c = curr[1];

                for (int d = 0; d < 4; d++) {
                    int nr = r + dr[d];
                    int nc = c + dc[d];

                    if (nr < 0 || nc < 0 ||
                        nr >= n || nc >= n ||
                        grid[nr][nc] == 1) {
                        continue;
                    }

                    // Mark visited and enqueue
                    grid[nr][nc] = 1;
                    q.offer(new int[]{nr, nc});
                }
            }
        }

        return distance;
    }
}
