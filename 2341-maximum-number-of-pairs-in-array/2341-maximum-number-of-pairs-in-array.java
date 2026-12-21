class Solution {
    public int[] numberOfPairs(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        int sum = 0;
        int count = 0;
        for (int key : map.keySet()) {
            int curr = map.get(key);
            count += curr / 2;
            sum += curr % 2;
        }
        return new int[] { count, sum };
    }
}