class Solution {
    public int countHousePlacements(int n) {
        final int MOD = 1_000_000_007;
        long[] dp = new long[n + 2];
        dp[1] = 2;
        dp[2] = 3;
        for (int i = 3; i <= n; i++) {
            dp[i] = (dp[i - 1] + dp[i - 2]) % MOD;
        }
        return (int) ((dp[n] * dp[n]) % MOD);
    }
}