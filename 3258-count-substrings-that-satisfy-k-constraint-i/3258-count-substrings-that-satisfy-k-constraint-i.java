class Solution {
    public int countKConstraintSubstrings(String s, int k) {
        int ans = 0, l = 0;
        int ones = 0, zeros = 0;

        for (int r = 0; r < s.length(); r++) {
            if (s.charAt(r) == '0') {
                zeros++;
            } else {
                ones++;
            }
            while (zeros > k && ones > k) {
                char lc = s.charAt(l);
                if (lc == '0') {
                    zeros--;
                } else {
                    ones--;
                }
                l++;
            }
            ans += r - l + 1;
        }
        return ans;
    }
}