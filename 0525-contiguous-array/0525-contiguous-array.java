class Solution {
    public int findMaxLength(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        int bal = 0, ans = 0;

        map.put(0, -1);

        for (int r = 0; r < nums.length; r++) {
            if (nums[r] == 0) bal--;
            else bal++;

            if (map.containsKey(bal)) {
                ans = Math.max(r - map.get(bal), ans);
            } else {
                map.put(bal, r);
            }
        }

        return ans;
    }
}