class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];

        int pp = 1;
        for(int i = 0; i < n; i++){
            res[i] = pp;
            pp *= nums[i];
        }

        int sp = 1;
        for(int i = n - 1; i >= 0; i--){
            res[i] *= sp;
            sp *= nums[i];
        }

        return res;
    }
}