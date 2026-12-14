class Solution {

    public double myPow(double x, int n){

        long N = n;

        if (N < 0) {
            x = 1 / x;
            N = -N;
        }

        return pow(x, N);
    }
    public double pow(double x, long n) {

        if(n == 0){
            return 1.0;
        }

        double halfPower = pow(x, n / 2);

        double optimizedPow = halfPower * halfPower;

        if(n % 2 != 0){
            optimizedPow = x * optimizedPow;
        }

        return optimizedPow;
    }
}