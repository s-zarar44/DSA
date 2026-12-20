class Solution {
    public int mostFrequentEven(int[] nums) {
        int n = nums.length;
        int[] freq = new int[100001];

        int max = -1;

        for (int num : nums) {
            if (num % 2 == 0) {
                freq[num]++;
                max = Math.max(max, freq[num]);
            }
        }

        for (int i = 0; i < freq.length; i+=2) {
            if (freq[i] == max) return i;
        }
        
        return -1;
    }
}