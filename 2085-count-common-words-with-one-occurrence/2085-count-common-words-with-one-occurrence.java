class Solution {
    public int countWords(String[] w1, String[] w2) {

        Map<String, Integer> map1 = new HashMap<>();
        for (String s1 : w1) {
            map1.put(s1, map1.getOrDefault(s1, 0) + 1);
        }

        Map<String, Integer> map2 = new HashMap<>();
        for (String s2 : w2) {
            map2.put(s2, map2.getOrDefault(s2, 0) + 1);
        }

        int count = 0;
        for (String str1 : map1.keySet()) {
            if (map1.get(str1) == 1 && map2.containsKey(str1) && map2.get(str1) == 1) {
                count++;
            }
        }

        for (String str2 : map2.keySet()) {
            if (map2.get(str2) == 1 && map1.containsKey(str2) && map1.get(str2) == 1) {
                continue;
            }
        }
        return count;
    }
}