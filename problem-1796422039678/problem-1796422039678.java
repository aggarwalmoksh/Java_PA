// Last updated: 12/5/2026, 3:37:19 AM
1class Solution {
2
3    public int findMax(int[] piles) {
4        int max = piles[0];
5
6        for (int i = 1; i < piles.length; i++) {
7            if (piles[i] > max) max = piles[i];
8        }
9
10        return max;
11    }
12
13    public int minEatingSpeed(int[] piles, int h) {
14        int low = 1;
15        int high = findMax(piles);
16
17        while (low <= high) {
18            int mid = low + (high - low) / 2;
19
20            long hours = 0;
21            for (int p : piles) {
22                hours += (int)(((long) p + mid - 1) / mid);
23            }
24
25            if (hours > h) {
26                low = mid + 1;
27            }
28            else {
29                high = mid - 1;
30            }
31        }
32        return low;
33    }
34}