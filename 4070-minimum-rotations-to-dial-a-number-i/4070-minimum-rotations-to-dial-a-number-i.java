class Solution {
    public int minRotations(String s) {
        int ans = 0, cur = 0;
        for(char ch : s.toCharArray()){
            int x = ch - '0';
            int d = Math.abs(cur - x);
            ans += Math.min(d, 10 - d);
            cur = x;
        }
        return ans;
    }
}