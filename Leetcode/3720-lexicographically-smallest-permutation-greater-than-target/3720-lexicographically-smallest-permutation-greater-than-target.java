class Solution {
    public String lexGreaterPermutation(String s, String target) {
        int n = s.length();
        int[] cnt = new int[26];

        for (char ch : s.toCharArray()) {
            cnt[ch - 'a']++;
        }

        StringBuilder prefix = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int x = target.charAt(i) - 'a';

            if (cnt[x] > 0) {
                prefix.append((char) ('a' + x));
                cnt[x]--;
                continue;
            }

            for (int c = x + 1; c < 26; c++) {
                if (cnt[c] > 0) {
                    prefix.append((char) ('a' + c));
                    cnt[c]--;
                    appendRemaining(prefix, cnt);
                    return prefix.toString();
                }
            }

            for (int j = i - 1; j >= 0; j--) {
                int old = prefix.charAt(j) - 'a';
                cnt[old]++;
                prefix.setLength(j);

                int t = target.charAt(j) - 'a';

                for (int c = t + 1; c < 26; c++) {
                    if (cnt[c] > 0) {
                        prefix.append((char) ('a' + c));
                        cnt[c]--;
                        appendRemaining(prefix, cnt);
                        return prefix.toString();
                    }
                }
            }

            return "";
        }

        for (int j = n - 1; j >= 0; j--) {
            int old = prefix.charAt(j) - 'a';
            cnt[old]++;
            prefix.setLength(j);

            int t = target.charAt(j) - 'a';

            for (int c = t + 1; c < 26; c++) {
                if (cnt[c] > 0) {
                    prefix.append((char) ('a' + c));
                    cnt[c]--;
                    appendRemaining(prefix, cnt);
                    return prefix.toString();
                }
            }
        }

        return "";
    }

    private void appendRemaining(StringBuilder sb, int[] cnt) {
        for (int c = 0; c < 26; c++) {
            while (cnt[c] > 0) {
                sb.append((char) ('a' + c));
                cnt[c]--;
            }
        }
    }
}