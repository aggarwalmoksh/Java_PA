// Last updated: 12/5/2026, 3:15:11 AM
1class Solution {
2    public int lastStoneWeight(int[] stones) {
3        PriorityQueue<Integer> maxh = new PriorityQueue<>(Collections.reverseOrder());
4
5        for (int stone : stones) {
6            maxh.add(stone);
7        }
8
9        if (maxh.size() == 1) return maxh.poll();
10
11        while (maxh.size() >= 2) {
12            int a = maxh.poll();
13            int b = maxh.poll();
14            if (a-b != 0) maxh.offer(a-b);
15        }
16
17        if (maxh.isEmpty()) return 0;
18        return maxh.poll();
19    }
20}