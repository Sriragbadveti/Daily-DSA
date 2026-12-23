class Solution {

    public int shortestPath(int[][] grid, int k) {
        int rows = grid.length;
        int cols = grid[0].length;
        if (k >= rows + cols - 2) {
            return rows + cols - 2;
        }

        boolean[][][] visited = new boolean[rows][cols][k + 1];
        visited[0][0][k] = true;

        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[] { 0, 0, k });

        int steps = 0;
        int[][] directions = { { 1, 0 }, { 0, 1 }, { 0, -1 }, { -1, 0 } };

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] current = queue.poll();
                int row = current[0], col = current[1], remaining = current[2];
                if (row == rows - 1 && col == cols - 1) {
                    return steps;
                }
                for (int[] direction : directions) {
                    int newRow = row + direction[0];
                    int newCol = col + direction[1];
                    if (newRow >= 0 && newRow < rows && newCol >= 0 && newCol < cols) {
                        int newRemaining = remaining - grid[newRow][newCol];
                        if (newRemaining >= 0 && !visited[newRow][newCol][newRemaining]) {
                            visited[newRow][newCol][newRemaining] = true;
                            queue.offer(new int[] { newRow, newCol, newRemaining });
                        }
                    }
                }
            }
            steps++;
        }
        return -1;
    }

}