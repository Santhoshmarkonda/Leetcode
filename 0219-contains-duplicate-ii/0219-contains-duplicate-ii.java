class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int l = 0;
        Map<Integer, Integer> map = new HashMap<>();

        for (int r = 0; r < nums.length; r++) {

            map.put(nums[r], map.getOrDefault(nums[r], 0) + 1);

            while (r - l > k) {
                map.put(nums[l], map.get(nums[l]) - 1);
                l++;
            }

            if (map.get(nums[r]) > 1) {
                return true;
            }
        }

        return false;
    }
}