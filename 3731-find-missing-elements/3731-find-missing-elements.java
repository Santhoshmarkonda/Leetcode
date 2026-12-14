class Solution {
    public List<Integer> findMissingElements(int[] nums) {

        Set <Integer> set = new HashSet<>();

        int max = nums[0];
        int min = nums[0];

        for(int n : nums){
            max = Math.max(n, max);
            min = Math.min(n, min);
            set.add(n);
        }
        
        List<Integer> ans = new ArrayList<>();

        for(int i = min + 1; i < max; i++){
            if(!set.contains(i)){
                ans.add(i);
            }
        }
        return ans;
    }
}