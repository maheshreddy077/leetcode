class Solution {
    public int findLengthOfLCIS(int[] nums) {

        int maxx = 1;
        int count = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i - 1] < nums[i]) {
                count++;
                maxx = Math.max(count, maxx);
            } else {
                count = 1;
            }
        }
        return maxx;
    }
}