class Solution {
    public String removeOccurrences(String s, String part) {
        int len = part.length();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            sb.append(ch);
        }

        while (sb.indexOf(part) != -1) {
            sb.delete(sb.indexOf(part), sb.indexOf(part) + len);
        }
        return sb.toString();
    }
}