class Solution {
    public int countWords(String[] w1, String[] w2) {
        Map<String, Integer> m1 = new HashMap<>();
        for (String s1 : w1) {
            m1.put(s1, m1.getOrDefault(s1, 0) + 1);
        }

        Map<String, Integer> m2 = new HashMap<>();
        for (String s2 : w2) {
            m2.put(s2, m2.getOrDefault(s2, 0) + 1);
        }

        int count = 0;
        for (String k1 : m1.keySet()) {
            if (m1.get(k1) == 1 && m2.containsKey(k1) && m2.get(k1) == 1) {
                count++;
            }
        }
        return count;
    }
}