class Solution {

    public int mostWordsFound(String[] sent) {
        int maxCount = 0;
        for (int i = 0; i < sent.length; i++) {
            int count = 1;
            for (int k = 0; k < sent[i].length(); k++) {
                char ch = sent[i].charAt(k);
                if (ch == ' ') {
                    count++;
                }
                maxCount = Math.max(maxCount, count);
            }
        }
        return maxCount;
    }
}