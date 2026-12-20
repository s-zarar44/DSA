class Solution {
    // public int rec(int[] nums, int i, int prev, int[][] dp) {
    //     if (i == 0) return 1;

    //     if (dp[i][prev] != -1) return dp[i][prev];
        // long count = 0;

        // for (int j = -1; j <= 1; j++) {
        //     if (prev+j >= 1 && prev+j <= nums[i-1]) {
        //         count += rec(nums, i-1, prev+j, dp);
        //     }
        // }
        
    //     return dp[i][prev] = (int) (count % 1000000007);
    // }
    public int countGoodArrays(int[] nums) {
        int n = nums.length;

        int total = 0;
        int[] prevRow = new int[102];

        for (int prev = 1; prev <= nums[0]; prev++) {
            prevRow[prev] = 1;
        }

        for (int i = 1; i < n; i++) {
            int[] currRow = new int[102];
            for (int prev = 1; prev <= nums[i]; prev++) {
                long count = (long) prevRow[prev-1] + prevRow[prev] + prevRow[prev+1];
                currRow[prev] = (int) (count % 1000000007);
            }
            prevRow = currRow;
        }

        for (int i = 1; i <= nums[n-1]; i++) {
            total = (total + prevRow[i]) % 1000000007;
        }

        return total;
    }
}