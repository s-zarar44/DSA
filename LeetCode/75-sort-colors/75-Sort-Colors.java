class Solution {
    public void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    public void sortColors(int[] nums) {
        int n = nums.length;

        int i = 0;
        int mid = 0;
        int j = n-1;

        while (mid <= j) {
            if (nums[mid] == 0) {
                swap(nums, mid, i);
                mid++;
                i++;
            } else if (nums[mid] == 1) {
                mid++;
            } else {
                swap(nums, mid, j);
                mid++;
                j--;
            }
        }
    }
}
