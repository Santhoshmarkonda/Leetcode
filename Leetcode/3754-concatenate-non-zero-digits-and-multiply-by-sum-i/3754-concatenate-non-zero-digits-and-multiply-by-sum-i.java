class Solution {
    public long sumAndMultiply(int n) {
        String str = String.valueOf(n);

        StringBuilder newStr = new StringBuilder();

        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) != '0'){
                newStr.append(str.charAt(i));
            }
        }

        if (newStr.length() == 0) {
            return 0;
        }

        long res = Long.parseLong(newStr.toString());

        long org = res;
        long sum = 0;

        while(res > 0){
            long rem = res%10;
            sum += rem;
            res /= 10;
        }

        return org * sum;
    }
}