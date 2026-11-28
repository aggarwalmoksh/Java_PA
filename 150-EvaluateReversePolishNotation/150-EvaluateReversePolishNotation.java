// Last updated: 11/28/2026, 11:41:04 AM
1class Solution {
2    public int evalRPN(String[] tokens) {
3        Stack<Integer> st = new Stack<>();
4
5        for (String token : tokens) {
6            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
7                int b = st.pop();
8                int a = st.pop();
9
10                if (token.equals("+")) st.push(a+b);
11                else if (token.equals("-")) st.push(a-b);
12                else if (token.equals("*")) st.push(a*b);
13                else st.push(a/b);
14            }
15            else {
16                st.push(Integer.parseInt(token));
17            }
18        }
19
20        return st.peek();
21    }
22}