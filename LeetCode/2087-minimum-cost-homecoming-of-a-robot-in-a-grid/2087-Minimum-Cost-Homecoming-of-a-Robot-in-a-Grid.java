class Solution {
    public int rec(int i, int j, int[] homePos, int[] rowCosts, int[] colCosts, int[][] dp) {
        if (i == homePos[0] && j == homePos[1]) return 0;
        if (dp[i][j] != -1) return dp[i][j];

        int best = Integer.MAX_VALUE;

        // Move one step toward home in the row direction
        if (i != homePos[0]) {
            int ni = i < homePos[0] ? i + 1 : i - 1;
            best = Math.min(best, rowCosts[ni] + rec(ni, j, homePos, rowCosts, colCosts, dp));
        }

        // Move one step toward home in the column direction
        if (j != homePos[1]) {
            int nj = j < homePos[1] ? j + 1 : j - 1;
            best = Math.min(best, colCosts[nj] + rec(i, nj, homePos, rowCosts, colCosts, dp));
        }

        return dp[i][j] = best;
    }

    public int minCost(int[] startPos, int[] homePos, int[] rowCosts, int[] colCosts) {
        int m = rowCosts.length;
        int n = colCosts.length;

        int[][] dp = new int[m][n];
        for (int[] row : dp) Arrays.fill(row, -1);

        return rec(startPos[0], startPos[1], homePos, rowCosts, colCosts, dp);
    }
}