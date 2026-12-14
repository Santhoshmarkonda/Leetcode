class Solution {
    public boolean divideArray(int[] nums) {

        if (nums.length % 2 != 0) {
            return false;
        }

        int max = Integer.MIN_VALUE;
        for (int num : nums) {
            max = Math.max(num, max);
        }

        int[] freq = new int[max + 1];

        for (int num : nums) {
            freq[num]++;
        }

        for (int i = 0; i < freq.length; i++) {
            if (freq[i] % 2 != 0) {
                return false;
            }
        }

        return true;
    }
}