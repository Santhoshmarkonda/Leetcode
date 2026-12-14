class Solution {
    public long findKthSmallest(int[] coins, int k) {
        long low = 1;
        long minCoin = Long.MAX_VALUE;
        for (int coin : coins) {
            minCoin = Math.min(minCoin, coin);
        }
        long high = minCoin * k;
        long ans = high;

        // Binary Search for the k-th smallest amount
        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (countAmountsLessOrEqual(coins, mid) >= k) {
                ans = mid;
                high = mid - 1; // Try to find a smaller valid amount
            } else {
                low = mid + 1;  // Increase the search space
            }
        }

        return ans;
    }

    // Counts how many valid amounts <= target using Inclusion-Exclusion
    private long countAmountsLessOrEqual(int[] coins, long target) {
        int n = coins.length;
        long count = 0;

        // Iterate through all non-empty subsets of coins using Bitmask
        int totalSubsets = 1 << n;
        for (int mask = 1; mask < totalSubsets; mask++) {
            long currentLcm = 1;
            int subsetSize = Integer.bitCount(mask);

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    currentLcm = lcm(currentLcm, coins[i]);
                    // Optimization: If LCM exceeds target, its count contribution will be 0
                    if (currentLcm > target) break;
                }
            }

            if (currentLcm <= target) {
                if (subsetSize % 2 == 1) {
                    count += target / currentLcm;
                } else {
                    count -= target / currentLcm;
                }
            }
        }

        return count;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
}
