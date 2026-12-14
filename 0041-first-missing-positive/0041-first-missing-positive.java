class Solution {
    public int firstMissingPositive(int[] nums) {
        boolean isPresent = false;
        int n = nums.length;
        for(int i = 0; i < n; i++){
            if(nums[i] == 1){
                isPresent = true;
            }
            if(nums[i] <= 0 || nums[i] > n){
                nums[i] = n + 1;
            }
        }

        if(!isPresent){
            return 1;
        }

        for(int i = 0; i < n;i++){
            int val = Math.abs(nums[i]);

            if(val == n){
                nums[0] = -Math.abs(nums[0]);
            } else if(val < n){
                nums[val] = -Math.abs(nums[val]);
            }
        }
        for(int i = 1; i < n; i++){
            if(nums[i] > 0){
                return i;
            }
        }
        if(nums[0] > 0){
            return n;
        }

        return n+1;
    }
}