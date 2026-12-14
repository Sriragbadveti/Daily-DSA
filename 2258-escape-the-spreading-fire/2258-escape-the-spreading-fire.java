
class Solution {
    int m;
    int n;
    int[][] fireTime;

    int[] dr = {-1, 1, 0, 0};
    int[] dc = {0, 0, -1, 1};

    public int maximumMinutes(int[][] grid) {

        m = grid.length;
        n = grid[0].length;

        fireTime = new int[m][n];

        for (int[] row : fireTime) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        // Step 1: Multi-source BFS from all fire cells
        Queue<int[]> queue = new LinkedList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    queue.offer(new int[]{i, j});
                    fireTime[i][j] = 0;
                }
            }
        }

        while (!queue.isEmpty()) {

            int[] node = queue.poll();

            int row = node[0];
            int col = node[1];

            for (int d = 0; d < 4; d++) {
                int nr = row + dr[d];
                int nc = col + dc[d];

                if (nr < 0 || nc < 0 ||
                    nr >= m || nc >= n ||
                    grid[nr][nc] == 2 ||
                    fireTime[nr][nc] != Integer.MAX_VALUE) {
                    continue;
                }

                fireTime[nr][nc] = fireTime[row][col] + 1;
                queue.offer(new int[]{nr, nc});
            }
        }

        // Step 2: Binary Search on Answer
        int low = 0;
        int high = 1_000_000_000;
        int ans = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (canReach(mid, grid)) {
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return ans;
    }

    // Step 3: Check if person can escape after waiting
    public boolean canReach(int waitTime, int[][] grid) {

        // Starting cell must be safe
        if (waitTime >= fireTime[0][0]) {
            return false;
        }

        boolean[][] visited = new boolean[m][n];

        Queue<int[]> queue = new LinkedList<>();

        queue.offer(new int[]{0, 0});
        visited[0][0] = true;

        int time = waitTime;

        while (!queue.isEmpty()) {

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                int[] node = queue.poll();

                int row = node[0];
                int col = node[1];

                for (int d = 0; d < 4; d++) {

                    int nr = row + dr[d];
                    int nc = col + dc[d];

                    if (nr < 0 || nc < 0 ||
                        nr >= m || nc >= n ||
                        grid[nr][nc] == 2 ||
                        visited[nr][nc]) {
                        continue;
                    }

                    int nextTime = time + 1;

                    // Reached the safehouse
                    if (nr == m - 1 && nc == n - 1) {
                        if (nextTime <= fireTime[nr][nc]) {
                            return true;
                        }
                    }

                    // Ordinary cells require strictly earlier arrival
                    else if (nextTime < fireTime[nr][nc]) {
                        visited[nr][nc] = true;
                        queue.offer(new int[]{nr, nc});
                    }
                }
            }

            time++;
        }

        return false;
    }
}
