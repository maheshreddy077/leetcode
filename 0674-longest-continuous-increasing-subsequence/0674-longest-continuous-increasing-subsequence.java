class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int max = 1;
        int streak = 1;
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] < nums[i + 1]) {
                streak++;
                max = Math.max(streak, max);
            } else {
                streak = 1;
            }
        }
        return max;
    }
}