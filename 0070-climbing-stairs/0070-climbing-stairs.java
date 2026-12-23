class Solution {
    public int climbStairs(int n) {
        int[] dp = new int[n];
        if(n <= 2) {
            return n;
        }
        int i;
        for(i = 2; i < n; i++) {
            dp[0] = 1;
            dp[1] = 2;
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n -1];    // or dp[i - 1]
    }
}