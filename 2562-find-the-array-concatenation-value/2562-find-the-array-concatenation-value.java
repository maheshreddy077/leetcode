class Solution {
    public long findTheArrayConcVal(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        long result = 0;
        while (left <= right) {
            String res = "";
            if (left != right) {
                res += nums[left];
                res += nums[right];
            } else {
                res += nums[left];
            }
            result += Long.parseLong(res);
            left++;
            right--;
        }
        return result;
    }
}