class Solution {
    public int[] frequencySort(int[] nums) {
        HashMap<Integer,Integer>  map = new HashMap<>();

        for(int ele : nums){
            map.put(ele,map.getOrDefault(ele,0)+1);
        }

        for(int i =0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(map.get(nums[i]) > map.get(nums[j]) || map.get(nums[i]) == map.get(nums[j]) && nums[i] < nums[j]){
                    int temp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = temp;
                }
            }
        }
        return nums;
    }
}