// Last updated: 11/28/2026, 1:27:21 AM
1class MedianFinder {
2    private PriorityQueue<Integer> minhq;
3    private PriorityQueue<Integer> maxhq;
4
5    public MedianFinder() {
6        minhq = new PriorityQueue<>();
7        maxhq = new PriorityQueue<>(Collections.reverseOrder());
8    }
9    
10    public void addNum(int num) {
11        maxhq.offer(num);
12        minhq.offer(maxhq.poll());
13        if (minhq.size() > maxhq.size()) {
14            maxhq.offer(minhq.poll());
15        }
16    }
17    
18    public double findMedian() {
19        if (maxhq.size() > minhq.size()) return maxhq.peek();
20        return (minhq.peek() + maxhq.peek()) / 2.0d;
21    }
22}
23
24/**
25 * Your MedianFinder object will be instantiated and called as such:
26 * MedianFinder obj = new MedianFinder();
27 * obj.addNum(num);
28 * double param_2 = obj.findMedian();
29 */