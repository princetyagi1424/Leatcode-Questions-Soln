class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length, ans = 0;
        int[][] dp = new int[m][n];
        for (int i = 0; i < m; i++) dp[i] = grid[i].clone();
        for (int i = m - 2; i >= 0; i--) {
            for (int j = 1; j < n - 1; j++) {
                if (grid[i][j] == 1) {
                    dp[i][j] = Math.min(Math.min(dp[i + 1][j - 1], dp[i + 1][j]), dp[i + 1][j + 1]) + 1;
                    ans += dp[i][j] - 1;
                }
            }
        }
        for (int i = 0; i < m; i++) dp[i] = grid[i].clone();
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n - 1; j++) {
                if (grid[i][j] == 1) {
                    dp[i][j] = Math.min(Math.min(dp[i - 1][j - 1], dp[i - 1][j]), dp[i - 1][j + 1]) + 1;
                    ans += dp[i][j] - 1;
                }
            }
        }
        return ans;
    }
}
