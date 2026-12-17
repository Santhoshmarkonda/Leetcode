class Solution {

    public static int count(int n) {
        int digits = 0;

        while (n > 0) {
            n = n / 10;   
            digits++;
        }

        return digits;
    }

    public int findNumbers(int[] nums) {
        int result = 0;

        for (int i = 0; i < nums.length; i++) {
            if (count(nums[i]) % 2 == 0) { 
                result++;
            }
        }

        return result;
    }
}
