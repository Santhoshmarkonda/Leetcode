class Solution {
    public int secondHighest(String s) {
        int max = Integer.MIN_VALUE;
        int secMax = Integer.MIN_VALUE;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) >= '0' && s.charAt(i) <= '9') {
                int val = s.charAt(i) - '0';
                if (val > max) {
                    secMax = max;
                    max = val;
                } else if (val > secMax && val != max) {
                    secMax = val;
                }
            }
        }
        return secMax == Integer.MIN_VALUE ? -1 : secMax;
    }
}