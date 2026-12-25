class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < n; i++) {
            set.add(nums[i]);
        }
        int max = 0;
        for (int num : set) {
            if (!set.contains(num-1)) {
                int currLen = 1;
                while (set.contains(num+1)) {
                    num++;
                    currLen++;
                }
                max = Math.max(currLen, max);
            }
        }
        return max;
    }
}