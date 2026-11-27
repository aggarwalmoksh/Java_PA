// Last updated: 11/27/2026, 6:03:56 PM
1class Solution {
2    public int fib(int n) {
3        int[] dp = new int[n+1];
4        Arrays.fill(dp, -1);
5        return solve(n, dp);
6    }
7
8    public int solve(int n, int[] dp) {
9        if (n <= 1) {
10            return n;
11        }
12        if (dp[n] != -1)  {
13            return dp[n];
14        }
15
16        dp[n] = solve(n-1, dp) + solve(n-2, dp);
17        return dp[n];
18    }
19}