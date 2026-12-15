class Solution {
    public int arithmeticTriplets(int[] nums, int diff) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            int j = i + 1;
            int k = nums.length - 1;

            while (j < k) {
                int fd = nums[j] - nums[i];
                int sd = nums[k] - nums[j];
                if (fd == diff && sd == diff) {
                    count++;
                }
                if (fd < diff) {
                    j++;
                } else if (sd < diff) {
                    k--;
                } else {
                    k--;
                }
            }
        }
        return count;
    }
}