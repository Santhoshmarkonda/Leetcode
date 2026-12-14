class Solution {
    public int minMergedInteger(int[] nums) {
        int ans = Integer.MAX_VALUE;

        for (int i = 0; i <= nums.length - 2; i += 2) {
            StringBuilder sb = new StringBuilder();
            sb.append(nums[i]);
            sb.append(nums[i + 1]);
            int num = Integer.parseInt(sb.toString());
            ans = Math.min(ans, num);
        }
        return ans;
    }
}