class Solution {
    public int findMaxK(int[] nums) {
        int max = 0;
        Arrays.sort(nums);

        for (int i = nums.length - 1; i >= 0; i--) {
            max = nums[i];
            int k = 0;
            while (k < i) {
                if ((nums[i] + nums[k]) == 0) {
                    return  Math.abs(nums[k]);
                }
                k++;
            }
        }
        return -1;
    }
}