// Last updated: 12/3/2026, 5:49:38 PM
1class Solution {
2    
3    public int uniquePaths(int m, int n) {
4        int[][] dp = new int[m][n];
5
6        for (int i = 0; i < m; i++) {
7            dp[i][0] = 1;
8        }
9
10        for (int j=0; j < n; j++) {
11            dp[0][j] = 1;
12        }
13
14        for (int i = 1; i < m; i++) {
15            for (int j = 1; j < n; j++) {
16                dp[i][j] = dp[i-1][j] + dp[i][j-1];
17            }
18        }
19        return dp[m-1][n-1];
20    }
21}