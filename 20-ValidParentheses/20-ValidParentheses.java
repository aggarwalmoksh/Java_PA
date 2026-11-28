// Last updated: 11/28/2026, 11:15:12 AM
1class Solution {
2    public boolean isValid(String s) {
3        Stack<Character> st = new Stack<>();
4
5        char[] chr = s.toCharArray();
6
7        for (char ch : chr) {
8            if (ch == '(') st.push(')');
9            else if (ch == '{') st.push('}');
10            else if (ch == '[') st.push(']');
11            else {
12                if (st.isEmpty() || ch != st.peek()) {
13                    return false;
14                }
15                st.pop();
16            }
17        }
18
19        if (st.isEmpty()) return true;
20        return false;
21    }
22}