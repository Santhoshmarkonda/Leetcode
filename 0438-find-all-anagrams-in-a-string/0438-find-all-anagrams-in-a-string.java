class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();

        int n1 = s.length();
        int n2 = p.length();

        if(n1 < n2){
            return ans;
        }

        int[] count1 = new int[26];
        int[] count2 = new int[26];

        for(char ch : p.toCharArray()){
            count1[ch - 'a']++;
        }

        int left = 0;

        for(int right = 0; right < n1 ; right++){

            count2[s.charAt(right)- 'a']++;

            if (right - left + 1 > n2) {
                count2[s.charAt(left) - 'a']--;
                left++;
            }

            if (right - left + 1 == n2) {
                if (Arrays.equals(count1, count2)) {
                    ans.add(left);
                }
            }
        }

        return ans;
    }
}