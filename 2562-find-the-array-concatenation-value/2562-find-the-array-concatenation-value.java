class Solution {
    public long findTheArrayConcVal(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        long result = 0;

        while (left <= right) {
            if (left != right) {
                String res = nums[left] + "" + nums[right];
                result += Long.parseLong(res);
            } else {
                result += nums[left];
            }
            left++;
            right--;
        }
        return result;
    }
}