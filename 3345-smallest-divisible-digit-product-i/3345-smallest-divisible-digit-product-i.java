class Solution {
    public int smallestNumber(int n, int t) {
        
        while (true) {
            if (product(n) % t == 0) {
                return n;
            }
            n++;
        }
    }

    private int product(int num) {

        if(num == 0){
            return 0;
        }

        int mul = 1;

        while (num > 0) {
            mul *= (num % 10);
            num /= 10;
        }

        return mul;
    }
}