class Solution {
    public int minRotations(int n, String s) {
        int base = d(0, s.charAt(0) - '0');

        for (int i = 1; i < n; i++) {
            base += d(s.charAt(i - 1) - '0', s.charAt(i) - '0');
        }
        int ans = base;

        ans = Math.min(ans, base - d(0, s.charAt(0) - '0') + d(0, s.charAt(n - 1) - '0'));

        for (int i = 1; i < n; i++) {
            int a = s.charAt(i - 1) - '0';
            int b = s.charAt(i) - '0';
            int c = s.charAt(n - 1) - '0';

            ans = Math.min(ans, base - d(a, b) + d(a, c));
        }
        return ans;
    }

    private int d(int a, int b) {
        int x = Math.abs(a - b);
        return Math.min(x, 10 - x);
    }
}