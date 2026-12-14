class Solution {
    public int missingMultiple(int[] nums, int k) {
        Set<Integer> set = new HashSet<>();
        for(int n : nums){
            set.add(n);
        }
        for(int i = 1; i <= nums.length + 1; i++){
            int multiple = k * i;
            if(!set.contains(multiple)){
                return multiple;
            }
        }
        return -1;
    }
}