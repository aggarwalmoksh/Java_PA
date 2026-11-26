// Last updated: 11/27/2026, 3:57:56 AM
1class Solution {
2    public long totalCost(int[] costs, int k, int candidates) {
3        PriorityQueue<Integer> left = new PriorityQueue<>();
4        PriorityQueue<Integer> right = new PriorityQueue<>();
5        
6        int i = 0, j = costs.length-1;
7        long total = 0;
8
9        while (i < candidates && i <= j) left.offer(costs[i++]);
10        while (j >= costs.length - candidates && i <= j) right.offer(costs[j--]);
11
12        while (k-- > 0) {
13            if (right.isEmpty() || (!left.isEmpty() && left.peek() <= right.peek())) {
14                total += left.poll();
15                if (i <= j) left.offer(costs[i++]);
16            }
17            else {
18                total += right.poll();
19                if (i <= j) right.offer(costs[j--]);
20            }
21        }
22
23        return total;
24
25    }
26}