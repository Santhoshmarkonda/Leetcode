class Solution {
    public String lexPalindromicPermutation(String s, String target) {
        int n = s.length();
        int[] cnt = new int[26];

        for (char c : s.toCharArray()) {
            cnt[c - 'a']++;
        }

        char mid = 0;
        int odd = 0;

        for (int i = 0; i < 26; i++) {
            if ((cnt[i] & 1) != 0) {
                odd++;
                mid = (char) ('a' + i);
            }
        }

        if (odd > 1) {
            return "";
        }

        int[] left = new int[26];

        for (int i = 0; i < 26; i++) {
            left[i] = cnt[i] / 2;
        }

        int half = n / 2;

        for (int i = 0; i < half; i++) {
            left[target.charAt(i) - 'a']--;
        }

        boolean valid = true;

        for (int x : left) {
            if (x < 0) {
                valid = false;
                break;
            }
        }

        if (valid) {
            String leftPart = target.substring(0, half);
            StringBuilder right = new StringBuilder();

            if (mid != 0) {
                right.append(mid);
            }

            right.append(new StringBuilder(leftPart).reverse());

            if (right.toString().compareTo(target.substring(half)) > 0) {
                return leftPart + right;
            }
        }

        int negative = 0;
        int max = -1;

        for (int i = 0; i < 26; i++) {
            if (left[i] < 0) {
                negative++;
            }

            if (left[i] > 0) {
                max = i;
            }
        }

        for (int i = half - 1; i >= 0; i--) {
            int cur = target.charAt(i) - 'a';

            left[cur]++;

            if (left[cur] == 0) {
                negative--;
            }

            if (left[cur] == 1) {
                max = Math.max(max, cur);
            }

            if (negative > 0 || max <= cur) {
                continue;
            }

            int next = cur + 1;

            while (left[next] == 0) {
                next++;
            }

            left[next]--;

            StringBuilder ans = new StringBuilder(target.substring(0, i));
            ans.append((char) ('a' + next));

            for (int c = 0; c < 26; c++) {
                for (int k = 0; k < left[c]; k++) {
                    ans.append((char) ('a' + c));
                }
            }

            String leftPart = ans.toString();

            StringBuilder result = new StringBuilder(leftPart);

            if (mid != 0) {
                result.append(mid);
            }

            result.append(new StringBuilder(leftPart).reverse());

            return result.toString();
        }

        return "";
    }
}