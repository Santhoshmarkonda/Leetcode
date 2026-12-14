class Solution {
    public int[] resultArray(int[] nums) {
        int n = nums.length;
        int[] nums1 = new int[n];
        int[] nums2 = new int[n];

        int idx1 = 0;
        int idx2 = 0;

        nums1[idx1++] = nums[0];
        nums2[idx2++] = nums[1];

        for(int i = 2; i < n; i++){
            if(nums1[idx1 - 1] > nums2[idx2 - 1]){
                nums1[idx1++] = nums[i];
            } else{
                nums2[idx2++] = nums[i];
            }
        }

        int k = 0;
        for(int j = 0; j < idx1; j++){
            nums[k++] = nums1[j];
        }

        for(int j = 0; j < idx2; j++){
            nums[k++] = nums2[j];
        }

        return nums;
    }
}