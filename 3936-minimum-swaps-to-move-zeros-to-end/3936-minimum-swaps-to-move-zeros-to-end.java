class Solution {
    public int minimumSwaps(int[] nums) {
        int i = 0;
        int j = nums.length - 1;

        int minoper = 0;
        while (i < j) {
            if (nums[i] == 0 && nums[j] != 0) {
               
                minoper++;
                i++;
                j--;
            } else if (nums[j] == 0) {
                j--;
            } else {
                i++;
            }
        }
        return minoper;
    }
}