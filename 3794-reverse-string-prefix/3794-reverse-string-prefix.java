class Solution {
    public String reversePrefix(String s, int k) {
        char[] characters = s.toCharArray();

        int left = 0;
        int right = k - 1;
        while (left < right) {
            char ch = characters[left];
            characters[left] = characters[right];
            characters[right] = ch;

            left++;
            right--;
        }

        StringBuilder sb = new StringBuilder();
        for (char ch : characters) {
            sb.append(ch);
        }

        return sb.toString();
    }
}