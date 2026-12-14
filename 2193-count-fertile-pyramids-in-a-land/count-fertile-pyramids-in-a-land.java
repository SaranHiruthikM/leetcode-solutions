class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int count = 0;

        // Part 1: Normal pyramids
        for (int r = 0; r < m - 1; r++) {
            for (int c = 1; c < n - 1; c++) {
                if (grid[r][c] == 1) {
                    count += expand(grid, r, c, 1);
                }
            }
        }

        // Part 2: Inverse pyramids
        for (int r = m - 1; r > 0; r--) {
            for (int c = 1; c < n - 1; c++) {
                if (grid[r][c] == 1) {
                    count += expand(grid, r, c, -1);
                }
            }
        }

        return count;
    }

    private int expand(int[][] grid, int r, int c, int dir) {
        int m = grid.length;
        int n = grid[0].length;
        int count = 0;

        int row = r + dir;
        int left = c - 1;
        int right = c + 1;

        while (row >= 0 && row < m &&
               left >= 0 && right < n) {

            for (int j = left; j <= right; j++) {
                if (grid[row][j] == 0) {
                    return count;
                }
            }

            count++;

            row += dir;
            left--;
            right++;
        }

        return count;
    }
}