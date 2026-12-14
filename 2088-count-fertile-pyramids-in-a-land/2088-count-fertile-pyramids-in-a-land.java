class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int totalPlots = 0;

        // 1. Count upright pyramids (bottom-to-top DP)
        int[][] dp = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    continue;
                }
                if (r == m - 1 || c == 0 || c == n - 1) {
                    dp[r][c] = 1;
                } else {
                    dp[r][c] = 1 + Math.min(
                            dp[r + 1][c],
                            Math.min(dp[r + 1][c - 1], dp[r + 1][c + 1]));
                }
                totalPlots += dp[r][c] - 1;
            }
        }

        // 2. Count inverse pyramids (top-to-bottom DP)
        int[][] invDp = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    continue;
                }
                if (r == 0 || c == 0 || c == n - 1) {
                    invDp[r][c] = 1;
                } else {
                    invDp[r][c] = 1 + Math.min(
                            invDp[r - 1][c],
                            Math.min(invDp[r - 1][c - 1], invDp[r - 1][c + 1]));
                }
                totalPlots += invDp[r][c] - 1;
            }
        }

        return totalPlots;
    }
}
