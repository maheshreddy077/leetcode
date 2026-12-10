class Solution {
    public boolean checkIfExist(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int j = i + 1;
            while (j < nums.length) {
                if (nums[i] == 2 * nums[j] || nums[i] * 2 == nums[j]) {
                    return true;
                }
                j++;
            }
        }
        return false;
    }
}