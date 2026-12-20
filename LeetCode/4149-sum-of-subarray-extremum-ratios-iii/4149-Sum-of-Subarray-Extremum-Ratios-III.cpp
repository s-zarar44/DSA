class Solution {
    public long extremumRatioSum(int[] nums) {
        int n = nums.length;
        if (n == 1) return 1;
        long sum = 0;
        int count = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i] == nums[i-1]) {
                count++;
            } else {
                sum += (long) count*(count+1)/2;
                count = 1;
            }
        }
        sum += (long) count*(count+1)/2;
        return sum;
    }
}