class Solution {
    public String reverseWords(String s) {
        String[] words = s.split(" ");
        StringBuilder str = new StringBuilder();

        int fv = get(words[0]);

        str.append(words[0]);

        for (int i = 1; i < words.length; i++) {
            str.append(" ");

            if (fv == get(words[i])) {
                str.append(new StringBuilder(words[i]).reverse());
            } else {
                str.append(words[i]);
            }
        }

        return str.toString();
    }

    public int get(String s) {
        int cnt = 0;

        for (char ch : s.toCharArray()) {
            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {
                cnt++;
            }
        }

        return cnt;
    }
}