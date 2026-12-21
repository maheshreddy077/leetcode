class Solution {
    public boolean isBalanced(String num) {

        int evensum = 0;
        for (int i = 0; i < num.length(); i += 2) {
            evensum += num.charAt(i) - '0';
        }

        int oddsum = 0;
        for (int i = 1; i < num.length(); i += 2) {
            oddsum += num.charAt(i) - '0';
        }
        return evensum == oddsum;
    }
}