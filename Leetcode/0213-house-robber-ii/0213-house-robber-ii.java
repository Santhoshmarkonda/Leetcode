class Solution {

    int robM(int[] nums, int i, int n, int[] dp) {
        if (n < i) return 0;
        if (n == i) return nums[i];

        if (dp[n] != -1) return dp[n];

        int rob = nums[n] + robM(nums, i, n - 2, dp);
        int skip = robM(nums, i, n - 1, dp);

        return dp[n] = Math.max(rob, skip);
    }

    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];

        int[] dp1 = new int[n];
        int[] dp2 = new int[n];

        Arrays.fill(dp1, -1);
        Arrays.fill(dp2, -1);

        return Math.max(
            robM(nums, 0, n - 2, dp1),
            robM(nums, 1, n - 1, dp2)
        );
    }
}