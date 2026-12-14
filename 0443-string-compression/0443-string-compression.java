class Solution {
    public int compress(char[] chars) {
        int n = chars.length;
        int i = 0;
        int idx = 0;

        while (i < n) {
            int start = i;

            while (i < n && chars[i] == chars[start]) {
                i++;
            }

            chars[idx++] = chars[start];
            int count = i - start;

            if (count > 1) {
                for (char ch : Integer.toString(count).toCharArray()) {
                    chars[idx++] = ch;
                }
            }
        }
        return idx;
    }
}