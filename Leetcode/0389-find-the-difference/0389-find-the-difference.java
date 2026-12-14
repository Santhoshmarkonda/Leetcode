class Solution {
    public char findTheDifference(String s, String t) {
        int a = 0;

        for(int i = 0; i < s.length(); i++){
            a ^= s.charAt(i);
            a ^= t.charAt(i);   
        }

        a ^= t.charAt(t.length() - 1);

        return (char) a;
    }
}