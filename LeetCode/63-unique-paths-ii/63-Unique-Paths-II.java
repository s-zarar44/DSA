class Solution {
    //    public int rec(int i, int j, int[][] obstacleGrid, int[][] dp) {
    //     if (i == 0 && j == 0) return obstacleGrid[i][j] == 0 ? 1 : 0;
    //     if (i < 0 || j < 0 || obstacleGrid[i][j] == 1) return 0;

    //     if (dp[i][j] != -1) return dp[i][j];

    //     int up = rec(i-1, j, obstacleGrid, dp);
    //     int left = rec(i, j-1, obstacleGrid, dp);

    //     return dp[i][j] = up + left;
    // }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;

        int[] prev = new int[n];

        if (obstacleGrid[0][0] == 1) return 0;
        else prev[0] = 1;

        for (int i = 0; i < m; i++) {
            int[] curr = new int[n];
            curr[0] = obstacleGrid[i][0] == 1 ? 0 : prev[0];
            for (int j = 0; j < n; j++) {
                if (i == 0 && j == 0) continue;
                if (obstacleGrid[i][j] == 1) {
                    curr[j] = 0;
                    continue;
                }
                
                int up = 0;
                if (i > 0) {
                    up = prev[j];
                }

                int left = 0;
                if (j > 0) {
                    left = curr[j-1];
                }

                curr[j] = up + left;
            }
            prev = curr;
        }
        return prev[n-1];
    }
}