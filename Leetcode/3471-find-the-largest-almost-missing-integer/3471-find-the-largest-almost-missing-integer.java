import java.util.Arrays;

class Solution {
    public int largestInteger(int[] nums, int k) {
        int n = nums.length;

        if (k == n) {
            int max = -1;
            for (int num : nums) {
                max = Math.max(max, num);
            }
            return max;
        }

        int[] freq = new int[51];
        for (int num : nums) {
            freq[num]++;
        }

        if (k == 1) {
            int max = -1;
            for (int num : nums) {
                if (freq[num] == 1) {
                    max = Math.max(max, num);
                }
            }
            return max;
        }

        int result = -1;
        if (freq[nums[0]] == 1) {
            result = Math.max(result, nums[0]);
        }
        if (freq[nums[n - 1]] == 1) {
            result = Math.max(result, nums[n - 1]);
        }

        return result;
    }
}