
class Solution {
    public int nearestExit(char[][] maze, int[] entrance) {

        int n = maze.length;
        int m = maze[0].length;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        int[][] distance = new int[n][m];

        for (int[] row : distance) {
            Arrays.fill(row, -1);
        }

        Queue<int[]> queue = new LinkedList<>();

        int sr = entrance[0];
        int sc = entrance[1];

        distance[sr][sc] = 0;
        queue.offer(new int[]{sr, sc});

        while (!queue.isEmpty()) {

            int[] node = queue.poll();

            int r = node[0];
            int c = node[1];

            // Explore 4 directions
            for (int i = 0; i < 4; i++) {

                int nr = r + dr[i];
                int nc = c + dc[i];

                // Boundary check
                if (nr < 0 || nc < 0 || nr >= n || nc >= m) {
                    continue;
                }

                // Wall or already visited
                if (maze[nr][nc] == '+' || distance[nr][nc] != -1) {
                    continue;
                }

                distance[nr][nc] = distance[r][c] + 1;

                // Check whether this is an exit
                if (nr == 0 || nr == n - 1 ||
                    nc == 0 || nc == m - 1) {
                    return distance[nr][nc];
                }

                queue.offer(new int[]{nr, nc});
            }
        }

        return -1;
    }
}
