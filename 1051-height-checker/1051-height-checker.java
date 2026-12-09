class Solution {
    public int heightChecker(int[] height) {
        int copy[] = new int[height.length];
        for (int i = 0; i < height.length; i++) {
            copy[i] = height[i];
        }
        Arrays.sort(copy);
        int count = 0;
        for (int i = 0; i < height.length; i++) {
            if (copy[i] != height[i]) {
                count++;
            }
        }
        return count;
    }
}