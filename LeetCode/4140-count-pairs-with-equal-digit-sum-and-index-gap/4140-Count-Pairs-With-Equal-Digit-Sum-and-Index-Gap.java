class Solution {
    public long countPairs(int[] nums, int d) {
        int n = nums.length;

        int[] sum = new int[n];
        
        for (int i = 0; i < n; i++) {
            int num = nums[i];
            int sumOfDigits = 0;

            while (num > 0) {
                sumOfDigits += num % 10;
                num /= 10;
            }
            sum[i] = sumOfDigits;
        }
    
        int[] freq = new int[100];

        long count = 0;

        for (int rightIndex = d; rightIndex < n; rightIndex++) {
            int leftIndex = rightIndex - d;
            freq[sum[leftIndex]]++;
            count += freq[sum[rightIndex]];
        }
        return count;
    }
}