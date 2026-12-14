class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        return count(grid, m, n, false) + count(grid, m, n, true);
    }

    private int count(int[][] grid, int m, int n, boolean flip) {
        int[][] dp = new int[m][n];
        int total = 0;
        for (int k = m - 1; k >= 0; k--) {
            int row = flip ? m - 1 - k : k;
            for (int j = 0; j < n; j++) {
                if (grid[row][j] == 0) {
                    continue;
                }
                if (k == m - 1 || j == 0 || j == n - 1) {
                    dp[k][j] = 1;
                } else {
                    dp[k][j] = 1 + Math.min(dp[k + 1][j - 1], Math.min(dp[k + 1][j], dp[k + 1][j + 1]));
                }
                total += dp[k][j] - 1;
            }
        }
        return total;
    }
}