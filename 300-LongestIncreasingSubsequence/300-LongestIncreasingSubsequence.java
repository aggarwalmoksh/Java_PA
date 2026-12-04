// Last updated: 12/5/2026, 3:50:37 AM
1class Solution {
2    public int binarySearch(ArrayList<Integer> tops, int x) {
3        int low = 0;
4        int high = tops.size();
5
6        while (low < high) {
7            int mid = low + (high - low) / 2;
8
9            if (tops.get(mid) < x) {
10                low = mid + 1;
11            }
12            else {
13                high = mid;
14            }
15        }
16
17        return low;
18    }
19
20
21    public int lengthOfLIS(int[] nums) {
22        ArrayList<Integer> tops = new ArrayList<>();
23
24        for (int x : nums) {
25            int i = binarySearch(tops, x);
26
27            if (i == tops.size()) {
28                tops.add(x);
29            } else {
30                tops.set(i, x);
31            }
32        }
33
34        return tops.size();
35    }
36}