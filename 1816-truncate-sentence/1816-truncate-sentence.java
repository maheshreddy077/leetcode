class Solution {
    public String truncateSentence(String s, int k) {

        int space_count = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == ' ') {
                space_count++;
                if (space_count == k) {
                    return s.substring(0, i);
                }
            }
        }
        return s;
    }
}