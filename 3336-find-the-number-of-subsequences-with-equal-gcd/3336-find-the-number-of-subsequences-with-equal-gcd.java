class Solution {
    private static final int MOD = 1_000_000_007;
    private int[][][] dp;

    public int subsequencePairCount(int[] nums) {
        int max = 0;
        for (int num : nums) {
            max = Math.max(max, num);
        }

        dp = new int[nums.length][max + 1][max + 1];

        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j <= max; j++) {
                Arrays.fill(dp[i][j], -1);
            }
        }

        return solve(0, 0, 0, nums);
    }

    private int solve(int index, int gcd1, int gcd2, int[] nums) {
        if (index == nums.length) {
            return (gcd1 == gcd2 && gcd1 != 0) ? 1 : 0;
        }

        if (dp[index][gcd1][gcd2] != -1) {
            return dp[index][gcd1][gcd2];
        }

        long ans = 0;

        // Option 1: Skip current element
        ans += solve(index + 1, gcd1, gcd2, nums);

        // Option 2: Put in first subsequence
        ans += solve(index + 1,
                gcd(gcd1, nums[index]),
                gcd2,
                nums);

        // Option 3: Put in second subsequence
        ans += solve(index + 1,
                gcd1,
                gcd(gcd2, nums[index]),
                nums);

        return dp[index][gcd1][gcd2] = (int) (ans % MOD);
    }

    private int gcd(int a, int b) {
        if (a == 0) return b;
        return gcd(b % a, a);
    }
}