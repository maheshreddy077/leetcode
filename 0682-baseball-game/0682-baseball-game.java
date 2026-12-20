class Solution {
    public int calPoints(String[] opr) {

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < opr.length; i++) {

            char ch = opr[i].charAt(0);

            if (ch == 'C' && !st.isEmpty()) {
                st.pop();
            } else if (ch == 'D') {
                st.push(st.peek() * 2);
            } else if (ch == '+') {
                int a = st.pop();
                int b = st.peek();
                st.push(a);
                st.push(a + b);
            } else {
                st.push(Integer.parseInt(opr[i]));
            }
        }
        int sum = 0;
        while (!st.isEmpty()) {
            sum += st.pop();
        }
        return sum;
    }
}