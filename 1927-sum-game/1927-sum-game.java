class Solution {
    public boolean sumGame(String num) {
        int n = num.length();
        int countL = 0;
        int countR = 0;
        int sumL = 0;
        int sumR = 0;

        for(int i = 0; i < n / 2; i++){
            char ch = num.charAt(i);
            if(ch == '?'){
                countL++;
            } else{
                sumL += (ch - '0');
            }
        }

        for(int i = n / 2; i < n; i++){
            char ch = num.charAt(i);
            if(ch == '?'){
                countR++;
            } else{
                sumR += (ch - '0');
            }
        }

        if(countL == countR){
            return sumL != sumR;
        }

        return 2 * (sumL - sumR) + 9 * (countL - countR) != 0;
    }
}