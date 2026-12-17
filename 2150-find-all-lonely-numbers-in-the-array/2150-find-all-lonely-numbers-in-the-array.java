class Solution {
    public List<Integer> findLonely(int[] nums) {
        List<Integer> list = new ArrayList<>();
        int n = nums.length;
        if(nums.length == 1){
            list.add(nums[0]);
            return list; 
        }

        Arrays.sort(nums);

        if(nums[1] - nums[0] > 1){
            list.add(nums[0]);
        }

        for(int i = 1; i < n - 1 ; i++){
            if(nums[i] - nums[i - 1] > 1 && nums[i + 1] - nums[i] > 1){
                list.add(nums[i]);
            }
        }

        if(nums[n-1] - nums[n-2] > 1){
            list.add(nums[n-1]);
        }

        return list;
    }
}