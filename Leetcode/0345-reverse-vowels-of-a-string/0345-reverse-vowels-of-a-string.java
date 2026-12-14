class Solution {

    private boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'
                || c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U';
    }

    public String reverseVowels(String s) {
        char[] c = s.toCharArray();

        int l = 0, r = c.length - 1;

        while(l < r){
            while(l < r && !isVowel(c[l])){
                l++;
            }

            while(l < r && !isVowel(c[r])){
                r--;
            }

            char temp = c[l];
            c[l] = c[r];
            c[r] = temp;
            l++;
            r--;
        }

        return new String(c);
    }
}