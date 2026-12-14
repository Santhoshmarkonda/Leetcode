class Solution {
    public int findMiddleIndex(int[] nums) {
        int sum = 0;
        for(int i:nums){
            sum += i;
        }
        int ls = 0;
        for(int i = 0; i < nums.length; i++){
            int rs = sum - ls - nums[i];
            if(ls == rs){
                return i;
            }
            ls += nums[i];
        }
        return -1;
    }
}