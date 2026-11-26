// Last updated: 11/27/2026, 1:51:11 AM
1class Solution {
2    public int findKthLargest(int[] nums, int k) {
3        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
4
5        for (int num : nums) {
6            minHeap.offer(num);
7            if (minHeap.size() > k) {
8                minHeap.poll();
9            }
10        }
11
12        return minHeap.peek();
13    }
14}