class Solution {
    public boolean uniformArray(int[] nums1) {
        int sOdd = Integer.MAX_VALUE;
        int sEven = Integer.MAX_VALUE;

        for (int x : nums1) {
            if (x % 2 == 0) {
                sEven = Math.min(sEven, x);
            } else {
                sOdd = Math.min(sOdd, x);
            }
        }

        if (sOdd == Integer.MAX_VALUE) {
            return true;
        }
        return sEven >= sOdd;
    }
}