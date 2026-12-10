class Solution {
    // public int rec(List<List<Integer>> triangle, int i, int j, int[][] dp) {
    //     if (i == triangle.size()-1) return triangle.get(i).get(j);
        
    //     if (dp[i][j] != -1) return dp[i][j];

    //     int val = triangle.get(i).get(j);

    //     int down = val + rec(triangle, i+1, j, dp);
    //     int downRight = val + rec(triangle, i+1, j+1, dp);

    //     return dp[i][j] = Math.min(down, downRight);

    // }
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[] prev = new int[n];

        for (int i = 0; i < n; i++) {
            prev[i] = triangle.get(n-1).get(i);
        }

        for (int i = n-2; i >= 0; i--) {
            int[] curr = new int[n];
            for (int j = 0; j <= i; j++) {
                int val = triangle.get(i).get(j);

                int down = val + prev[j];
                int downRight = val + prev[j+1];

                curr[j] = Math.min(down, downRight);
            }
            prev = curr;
        }
        return prev[0];
    }
}