class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int left = 0;
        double maxAvg = Integer.MIN_VALUE;
        int sum = 0;

        for(int right = 0; right < nums.length; right++){
            sum += nums[right];
            if(right - left + 1 == k){
                double avg = (double)sum / k;
                maxAvg = Math.max(maxAvg, avg);
                sum -= nums[left];
                left++;
            }
        }
        return maxAvg;
    }
}