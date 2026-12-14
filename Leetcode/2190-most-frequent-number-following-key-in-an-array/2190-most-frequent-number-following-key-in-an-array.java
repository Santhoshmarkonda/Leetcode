class Solution {
    public int mostFrequent(int[] nums, int key) {

        int[] freq = new int[1001]; // because nums[i] ≤ 1000

        // Count frequency of numbers appearing immediately after key
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == key) {
                freq[nums[i + 1]]++;
            }
        }

        // Find the max frequency
        int maxFreq = 0;
        int result = 0;

        for (int value = 0; value <= 1000; value++) {
            if (freq[value] > maxFreq) {
                maxFreq = freq[value];
                result = value;
            }
        }

        return result;
    }
}
