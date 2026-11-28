// Last updated: 11/28/2026, 11:26:18 AM
1class MinStack {
2    private Stack<Integer> st;
3    private Stack<Integer> minStack;
4
5    public MinStack() {
6        st = new Stack<>();
7        minStack = new Stack<>();
8    }
9    
10    public void push(int value) {
11        st.push(value);
12        if (!minStack.isEmpty() && minStack.peek() >= value) {
13            minStack.push(value);
14        }
15        else if (minStack.isEmpty()) {
16            minStack.push(value);
17        }
18    }
19    
20    public void pop() {
21        if (!st.isEmpty()) {
22            if (st.peek().equals(minStack.peek())) {
23                st.pop();
24                minStack.pop();
25            }
26            else {
27                st.pop();
28            }
29        }
30        
31    }
32    
33    public int top() {
34        return st.peek();
35    }
36    
37    public int getMin() {
38        return minStack.peek();
39        
40    }
41}
42
43/**
44 * Your MinStack object will be instantiated and called as such:
45 * MinStack obj = new MinStack();
46 * obj.push(value);
47 * obj.pop();
48 * int param_3 = obj.top();
49 * int param_4 = obj.getMin();
50 */