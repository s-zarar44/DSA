class Solution {
    // public int rec(int[][] grid, int i, int j1, int j2, int[][][] dp) {
    //     if (j1 < 0 || j1 >= grid[0].length || j2 < 0 || j2 >= grid[0].length) return 0;
    //     if (i == grid.length-1) {
    //         if (j1 == j2) return grid[i][j1];
    //         else return grid[i][j1] + grid[i][j2];
    //     }

    //     if (dp[i][j1][j2] != -1) return dp[i][j1][j2];

    //     int sum = 0;

    //     for (int k1 = -1; k1 <= 1; k1++) {
    //         for (int k2 = -1; k2 <= 1; k2++) {
    //              if (j1 == j2) {
    //                 sum = Math.max(sum, grid[i][j1] + rec(grid, i+1, j1+k1, j2+k2, dp));
    //             } else {
    //                 sum = Math.max(sum, grid[i][j1] + grid[i][j2] + rec(grid, i+1, j1+k1, j2+k2, dp));
    //             }
    //         }
    //     }
    //     return dp[i][j1][j2] = sum;
    // }
    public int cherryPickup(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] prev = new int[n][n];

        for (int j1 = 0; j1 < n; j1++) {
            for (int j2 = 0; j2 < n; j2++) {
                if (j1 == j2) prev[j1][j2] = grid[m-1][j1];
                else prev[j1][j2] = grid[m-1][j1] + grid[m-1][j2];
            }
        }

        for (int i = m-2; i >= 0; i--) {
            int[][] curr = new int[n][n];
            for (int j1 = 0; j1 < n; j1++) {
                for (int j2 = 0; j2 < n; j2++) {
                    int sum = 0;
                    for (int k1 = -1; k1 <= 1; k1++) {
                        for (int k2 = -1; k2 <= 1; k2++) {
                            if (j1+k1 < 0 || j1+k1 >= n ||
                                j2+k2 < 0 || j2+k2 >= n) {
                                continue;
                            }

                            int cherries = grid[i][j1];

                            if (j1 != j2) {
                                cherries += grid[i][j2];
                            }

                            sum = Math.max(sum, cherries + prev[j1+k1][j2+k2]);
                        }
                    }
                    curr[j1][j2] = sum;
                }
            }
            prev = curr;
        }
        return prev[0][n-1];
    }
}