// Last updated: 12/17/2026, 11:41:23 PM
1class Solution {
2    public int coinChange(int[] coins, int amount) {
3        int max= amount + 1;
4        int[] dp = new int[max];
5        Arrays.fill(dp, max);
6
7        dp[0] = 0;
8
9        for (int i = 1; i <= amount; i++) {
10            for (int coin : coins) {
11                if (i - coin >= 0) {
12                    dp[i] = Math.min(dp[i], dp[i-coin] + 1);
13                }
14            }
15        }
16
17        if (dp[amount] > amount) return -1;
18        return dp[amount];
19    }
20}