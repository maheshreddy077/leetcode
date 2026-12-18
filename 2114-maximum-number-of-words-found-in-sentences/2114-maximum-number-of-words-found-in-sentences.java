class Solution {
    private int countWords(String s) {
        String[] sarr = s.split(" ");
        return sarr.length;
    }

    public int mostWordsFound(String[] sent) {
        int maxCount = 0;
        for (int i = 0; i < sent.length; i++) {
            maxCount = Math.max(maxCount, countWords(sent[i]));
        }

        return maxCount;
    }
}