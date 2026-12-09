class Solution {
    // public int rec(int i, int j, int[][] dp) {
    //     if (i == 0 && j == 0) return 1;
    //     if (i < 0 || j < 0) return 0;

    //     if (dp[i][j] != -1) return dp[i][j];

    //     int up = rec(i-1, j, dp);
    //     int left = rec(i, j-1, dp);

    //     return dp[i][j] = up + left;
    // }
    public int uniquePaths(int m, int n) {
        int[] prev = new int[n];
        Arrays.fill(prev, 1);

        for (int i = 1; i < m; i++) {
            int[] curr = new int[n];
            curr[0] = 1;
            for (int j = 1; j < n; j++) {
               
                int up = prev[j];
                int left = curr[j-1];

                curr[j] = up + left;
            }
            prev = curr;
        }
        return prev[n-1];
    }
}