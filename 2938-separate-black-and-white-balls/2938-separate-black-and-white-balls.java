class Solution {
    public long minimumSteps(String s) {
        long ans = 0;
        int idx = 0;

        for (int r = 0; r < s.length(); r++) {
            if (s.charAt(r) == '0') {
                ans += r - idx;
                idx++;
            }
        }

        return ans;
    }
}