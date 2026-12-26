class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;

        for (int num : nums) {
            total += num;
        }

        long leftSum = 0;
        long minAvg = Long.MAX_VALUE;
        int res = -1;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];

            long rightSum = total - leftSum;

            long leftAvg = leftSum / (i + 1);

            long rightAvg = (i == n - 1)
                    ? 0
                    : rightSum / (n - i - 1);

            long avg = Math.abs(leftAvg - rightAvg);

            if (avg < minAvg) {
                minAvg = avg;
                res = i;
            }
        }
        return res;
    }
}