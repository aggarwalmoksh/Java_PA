// Last updated: 12/3/2026, 6:05:46 PM
1class Solution {
2    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
3        int m = obstacleGrid.length;
4        int n = obstacleGrid[0].length;
5
6        if (obstacleGrid[0][0] == 1 || obstacleGrid[m-1][n-1] == 1) {
7            return 0;
8        }
9
10        int dp[][] = new int[m][n];
11
12        dp[0][0] = 1;
13
14        for (int i = 1; i < m; i++) {
15            if (obstacleGrid[i][0] == 0) {
16                dp[i][0] = dp[i-1][0];
17            }
18        }
19
20        for (int j = 1; j < n; j++) {
21            if (obstacleGrid[0][j] == 0) {
22                dp[0][j] = dp[0][j-1];
23            }
24        }
25
26        for (int i = 1; i < m; i++) {
27            for (int j = 1; j < n; j++) {
28                if (obstacleGrid[i][j] == 0) {
29                    dp[i][j] = dp[i-1][j] + dp[i][j-1];
30                }
31            }
32        }
33
34        return dp[m-1][n-1];
35
36
37    }
38}