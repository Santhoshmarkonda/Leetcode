class Solution {

    Boolean[][] dp;

    boolean solve(int[] a, int i, int t, Boolean[][] dp) {
        if (t == 0) return true;
        if (i == a.length) return false;

        if(dp[i][t] != null) return dp[i][t];

        dp[i][t] = solve(a, i + 1, t, dp) ||
               (a[i] <= t && solve(a, i + 1, t - a[i], dp));

        return dp[i][t];
    }

    public boolean canPartition(int[] nums) {
        int sum = 0;

        for (int n : nums) sum += n;

        if (sum % 2 != 0) return false;

        dp = new Boolean[nums.length][(sum / 2) + 1];

        return solve(nums, 0, sum / 2, dp);
    }
}