class Solution {
    // public int rec(int i, int[] nums, int[] dp) {
    //     if (i == 0) return nums[i];
    //     if (i == 1) return Math.max(nums[0], nums[1]);
    //     if (dp[i] != -1) return dp[i];

    //     int take = nums[i] + rec(i-2, nums, dp);
    //     int notTake = rec(i-1, nums, dp);
    //     return dp[i] = Math.max(take, notTake);
    // }
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];
        int[] dp = new int[n];

        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);
        for (int i = 2; i < n; i++) {
            int take = nums[i] + dp[i-2];
            int notTake = dp[i-1];
            dp[i] = Math.max(take, notTake);
        }
        return dp[n-1];
    }
}