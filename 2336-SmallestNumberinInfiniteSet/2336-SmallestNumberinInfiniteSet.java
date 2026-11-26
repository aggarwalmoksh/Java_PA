// Last updated: 11/27/2026, 2:21:09 AM
1class SmallestInfiniteSet {
2    private PriorityQueue<Integer> minHeap;
3    private int start;
4    private Set<Integer> set;
5
6    public SmallestInfiniteSet() {
7        minHeap = new PriorityQueue<>();
8        set = new HashSet<>();
9        start = 1;
10
11    }
12    
13    public int popSmallest() {
14        if (!minHeap.isEmpty()) {
15            int val = minHeap.poll();
16            set.remove(val);
17            return val;
18        }
19        return start++;
20    }
21    
22    public void addBack(int num) {
23        if (num < start && !set.contains(num)) {
24            minHeap.offer(num);
25            set.add(num);
26        }
27    }
28}
29
30/**
31 * Your SmallestInfiniteSet object will be instantiated and called as such:
32 * SmallestInfiniteSet obj = new SmallestInfiniteSet();
33 * int param_1 = obj.popSmallest();
34 * obj.addBack(num);
35 */